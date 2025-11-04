package com.cajero.cqrs;

import com.cajero.apiservice.ApiExternaService;
import com.cajero.dao.AccountDAO;
import com.cajero.dao.AtmDAO;
import com.cajero.model.Account;
import com.cajero.model.Atm;
import com.cajero.viewmodel.RespuestaViewModel;
import com.cajero.viewmodel.RetiroViewModel;

public class OperacionesCQRS {

    // ID del cajero que estamos usando (lo fijamos en 1) [cite: 6]
    private static final int ID_CAJERO_ACTUAL = 1;

    // Las capas que usaremos
    private AccountDAO accountDAO = new AccountDAO();
    private AtmDAO atmDAO = new AtmDAO();
    private ApiExternaService apiExterna = new ApiExternaService();

    /**
     * Lógica principal de negocio para un retiro
     */
    public RespuestaViewModel realizarRetiro(RetiroViewModel vm) {
        
        // Identificamos el tipo de tarjeta (Banco Local vs Externo) [cite: 5]
        boolean esExterna = vm.getNoTarjeta().startsWith("5");

        // --- VALIDACIÓN #1: QUE EL CAJERO TENGA DINERO ---
        // (Esta validación se hace para AMBOS tipos de retiro) [cite: 30]
        Atm cajero = atmDAO.getAtmById(ID_CAJERO_ACTUAL);
        if (cajero == null) {
            return new RespuestaViewModel(false, "Error: Cajero fuera de servicio.");
        }
        if (cajero.getBalance() < vm.getMonto()) {
            return new RespuestaViewModel(false, "Error: El cajero no tiene fondos suficientes.");
        }
        
        // --- INICIA LÓGICA DE RETIRO ---
        
        if (esExterna) {
            // --- FLUJO BANCO EXTERNO (API-a-API) --- [cite: 27]
            
            // 1. Llamamos a la API del compañero
            boolean exitoExterno = apiExterna.retirarExterno(vm.getNoTarjeta(), vm.getMonto(), vm.getNip());
            
            if (!exitoExterno) {
                // Si la API externa falló (mal NIP, sin fondos), rebotamos el error
                return new RespuestaViewModel(false, "Error: El otro banco rechazó la transacción (NIP o fondos incorrectos).");
            }
            
            // 2. Si el otro banco SÍ lo aprobó, descontamos de NUESTRO cajero
            cajero.setBalance(cajero.getBalance() - vm.getMonto());
            atmDAO.updateBalance(cajero);
            
            return new RespuestaViewModel(true, "Retiro externo exitoso. Tome su dinero.");
            
        } else {
            // --- FLUJO BANCO LOCAL --- [cite: 25]
            
            // 1. Buscamos la cuenta local
            Account cuenta = accountDAO.getByCardNumber(vm.getNoTarjeta());
            
            // 2. VALIDACIÓN #2: NIP CORRECTO [cite: 29]
            if (cuenta == null || !cuenta.getPin().equals(vm.getNip())) {
                return new RespuestaViewModel(false, "Error: Número de tarjeta o NIP incorrectos.");
            }
            
            // 3. VALIDACIÓN #3: SALDO SUFICIENTE EN CUENTA [cite: 30]
            if (cuenta.getBalance() < vm.getMonto()) {
                return new RespuestaViewModel(false, "Error: No tiene fondos suficientes en su cuenta.");
            }
            
            // 4. ¡ÉXITO! Realizamos los descuentos
            double nuevoSaldoCuenta = cuenta.getBalance() - vm.getMonto();
            double nuevoSaldoCajero = cajero.getBalance() - vm.getMonto();
            
            cuenta.setBalance(nuevoSaldoCuenta);
            cajero.setBalance(nuevoSaldoCajero);
            
            // Actualizamos ambas tablas
            accountDAO.updateBalance(cuenta);
            atmDAO.updateBalance(cajero);
            
            RespuestaViewModel respuesta = new RespuestaViewModel(true, "Retiro exitoso. Tome su dinero.");
            respuesta.setNewBalance(nuevoSaldoCuenta);
            return respuesta;
        }
    }
}
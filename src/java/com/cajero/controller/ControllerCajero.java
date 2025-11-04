package com.cajero.controller;

import com.cajero.cqrs.OperacionesCQRS;
import com.cajero.viewmodel.RespuestaViewModel;
import com.cajero.viewmodel.RetiroViewModel;

public class ControllerCajero {

    private OperacionesCQRS cqrs = new OperacionesCQRS();

    /**
     * Orquesta la petición de retiro
     */
    public RespuestaViewModel retirar(RetiroViewModel vm) {
        
        // 1. Validación de entrada (simple)
        if (vm.getMonto() <= 0) {
            return new RespuestaViewModel(false, "Error: El monto a retirar debe ser positivo.");
        }
        
        // 2. Llama a la capa de lógica de negocio (CQRS)
        return cqrs.realizarRetiro(vm);
    }
}
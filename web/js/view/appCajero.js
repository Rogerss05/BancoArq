/**
 * V (Vista) de MVP.
 * Escucha el HTML y llama al Presentador.
 */
document.addEventListener('DOMContentLoaded', () => {
    
    // 1. Instanciamos el Presentador
    const presentador = new CajeroPresentador();

    // 2. Obtenemos los elementos del HTML
    const btnRetirar = document.getElementById('btnRetirar');
    const txtTarjeta = document.getElementById('txtTarjeta');
    const txtMonto = document.getElementById('txtMonto');
    const txtNip = document.getElementById('txtNip');
    const divMensaje = document.getElementById('divMensaje');

    // 3. Escuchamos el evento 'click' del botón
    btnRetirar.addEventListener('click', async (event) => {
        event.preventDefault(); 
        
        const tarjeta = txtTarjeta.value;
        const monto = txtMonto.value;
        const nip = txtNip.value;

        // Limpiamos el mensaje anterior
        divMensaje.className = 'mensaje';
        divMensaje.innerText = 'Procesando...';
        
        // 4. Llamamos al Presentador
        const response = await presentador.retirar(tarjeta, monto, nip);

        // 5. Mostramos la respuesta del Back-End
        divMensaje.innerText = response.message;
        if (response.success) {
            divMensaje.className = 'mensaje exito';
            // Limpiamos los campos
            txtTarjeta.value = "";
            txtMonto.value = "";
            txtNip.value = "";
        } else {
            divMensaje.className = 'mensaje error';
        }
    });
});
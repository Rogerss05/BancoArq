/**
 * P (Presenter) de MVP.
 * Contiene la lógica fetch para llamar al Back-End.
 */
class CajeroPresentador {

    constructor() {
        // ¡OJO! Asegúrate de que '/proyecto_cajero' sea el nombre de tu proyecto
        this.apiBaseUrl = '/BancoArq/api/cajero';
    }

    /**
     * Llama al endpoint POST /api/cajero/retirar
     */
    async retirar(tarjeta, monto, nip) {
        
        const url = `${this.apiBaseUrl}/retirar`;

        // 1. Creamos el ViewModel que espera nuestra API Java
        const retiroViewModel = {
            noTarjeta: tarjeta,
            monto: parseFloat(monto), // Aseguramos que sea un número
            nip: nip
        };

        try {
            const response = await fetch(url, {
                method: 'POST',
                headers: {
                    'Content-Type': 'application/json'
                },
                body: JSON.stringify(retiroViewModel)
            });

            // Leemos la respuesta JSON (nuestro RespuestaViewModel)
            const result = await response.json(); 

            if (response.ok) { // 200 (OK)
                return result; // Devuelve {success: true, message: "..."}
            } else { // 400 (Bad Request) o 500
                return result; // Devuelve {success: false, message: "Error..."}
            }
            
        } catch (error) {
            return { success: false, message: 'Error de conexión: ' + error.message };
        }
    }
}
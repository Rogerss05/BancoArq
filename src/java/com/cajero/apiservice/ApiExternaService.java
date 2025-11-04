package com.cajero.apiservice;

import com.cajero.viewmodel.ExternoRetiroDTO;
import com.google.gson.Gson;
import jakarta.ws.rs.client.Client;
import jakarta.ws.rs.client.ClientBuilder;
import jakarta.ws.rs.client.Entity;
import jakarta.ws.rs.core.MediaType;
import jakarta.ws.rs.core.Response;

public class ApiExternaService {

    // ¡¡PREGÚNTALE A TU COMPAÑERO SU URL BASE (ej. http://localhost:3000)!!
    private static final String API_EXTERNA_URL = "http://localhost:3000/api/account/withdraw";

    private Client client = ClientBuilder.newClient();
    private Gson gson = new Gson();

    /**
     * Llama al endpoint POST /external-withdraw de la API de tu compañero
     */
    public boolean retirarExterno(String tarjeta, double monto, String pin) {
        System.out.println("ApiExternaService: Llamando a API externa...");

        try {
            // 1. Creamos el DTO que espera la API externa
            ExternoRetiroDTO dto = new ExternoRetiroDTO(tarjeta, monto, pin);
            String jsonPayload = gson.toJson(dto);

            // 2. Hacemos la llamada POST
            Response response = client.target(API_EXTERNA_URL)
                                    .request(MediaType.APPLICATION_JSON)
                                    .post(Entity.entity(jsonPayload, MediaType.APPLICATION_JSON));
            
            // 3. Verificamos la respuesta
            if (response.getStatus() == 200 || response.getStatus() == 201) {
                // (Opcional: puedes leer la respuesta JSON de ellos)
                // AccountResponseDto respuesta = gson.fromJson(response.readEntity(String.class), AccountResponseDto.class);
                // if(respuesta.isSuccess()) ...
                System.out.println("ApiExternaService: Retiro externo EXITOSO.");
                return true;
            } else {
                // Si el NIP es incorrecto o no tiene fondos, su API dará error
                String error = response.readEntity(String.class);
                System.err.println("ApiExternaService: Falla en API externa: " + error);
                return false;
            }

        } catch (Exception e) {
            System.err.println("Error al conectar con API externa: " + e.getMessage());
            return false;
        }
    }
}
package com.cajero.rest;

import com.cajero.controller.ControllerCajero;
import com.cajero.viewmodel.RespuestaViewModel;
import com.cajero.viewmodel.RetiroViewModel;
import com.google.gson.Gson;
import jakarta.ws.rs.Consumes;
import jakarta.ws.rs.POST;
import jakarta.ws.rs.Path;
import jakarta.ws.rs.Produces;
import jakarta.ws.rs.core.MediaType;
import jakarta.ws.rs.core.Response;

@Path("cajero") // Ruta: /api/cajero
public class RESTCajero {

    private ControllerCajero controller = new ControllerCajero();
    private Gson gson = new Gson();

    /**
     * Endpoint para realizar el retiro
     * Ruta: POST /api/cajero/retirar
     */
    @POST
    @Path("retirar")
    @Consumes(MediaType.APPLICATION_JSON)
    @Produces(MediaType.APPLICATION_JSON)
    public Response retirar(String jsonRetiro) {
        try {
            // 1. Recibimos el ViewModel del front-end
            RetiroViewModel vm = gson.fromJson(jsonRetiro, RetiroViewModel.class);
            
            // 2. Llamamos al Controlador
            RespuestaViewModel respuesta = controller.retirar(vm);
            
            // 3. Respondemos al front-end
            if (respuesta.isSuccess()) {
                return Response.ok(gson.toJson(respuesta)).build();
            } else {
                return Response.status(Response.Status.BAD_REQUEST)
                               .entity(gson.toJson(respuesta))
                               .build();
            }
            
        } catch (Exception e) {
            return Response.status(Response.Status.INTERNAL_SERVER_ERROR)
                           .entity("Error inesperado en el servidor: " + e.getMessage())
                           .build();
        }
    }
}
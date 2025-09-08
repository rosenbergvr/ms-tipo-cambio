package org.abcbank.resource;

import jakarta.inject.Inject;
import jakarta.validation.constraints.NotBlank;
import jakarta.ws.rs.*;
import jakarta.ws.rs.core.MediaType;
import jakarta.ws.rs.core.Response;
import org.abcbank.client.TipoCambioResponse;
import org.abcbank.service.TipoCambioService;

@Path("/tipo-cambio")
@Produces(MediaType.APPLICATION_JSON)
public class TipoCambioResource {

    @Inject
    TipoCambioService tipoCambioService;

    @GET
    public Response consultarTipoCambio(@QueryParam("dni") @NotBlank(message = "El DNI es obligatorio") String dni) {
        try {
            TipoCambioResponse response = tipoCambioService.consultarTipoCambio(dni);
            return Response.ok(response).build();
        } catch (RuntimeException e) {
            return Response.status(Response.Status.TOO_MANY_REQUESTS)
                    .entity(e.getMessage())
                    .build();
        }
    }
}

package br.unitins.resource;

import br.unitins.dto.EnumResponseDTO;
import br.unitins.model.CorLuva;
import jakarta.ws.rs.Consumes;
import jakarta.ws.rs.GET;
import jakarta.ws.rs.Path;
import jakarta.ws.rs.PathParam;
import jakarta.ws.rs.Produces;
import jakarta.ws.rs.core.MediaType;
import jakarta.ws.rs.core.Response;
import jakarta.ws.rs.core.Response.Status;

import java.util.Arrays;

@Path("/corluvas")
@Produces(MediaType.APPLICATION_JSON)
@Consumes(MediaType.APPLICATION_JSON)
public class CorLuvaResource {

    @GET
    public EnumResponseDTO[] buscarTodos() {
        return Arrays.stream(CorLuva.values())
                .map(c -> new EnumResponseDTO(c.getId(), c.getNome()))
                .toArray(EnumResponseDTO[]::new);
    }

    @GET
    @Path("/{id}")
    public Response encontrarPorId(@PathParam("id") String id) {
        long valorId;
        try {
            valorId = Long.parseLong(id);
        } catch (NumberFormatException e) {
            return Response.status(Status.BAD_REQUEST).build();
        }

        CorLuva corLuva = CorLuva.valueOf(valorId);
        if (corLuva == null) {
            return Response.status(Status.NOT_FOUND).build();
        }

        return Response.ok(new EnumResponseDTO(corLuva.getId(), corLuva.getNome())).build();
    }
    
}

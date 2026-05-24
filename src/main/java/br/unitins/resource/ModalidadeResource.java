package br.unitins.resource;

import br.unitins.dto.EnumResponseDTO;
import br.unitins.model.Modalidade;

import jakarta.ws.rs.Consumes;
import jakarta.ws.rs.GET;
import jakarta.ws.rs.Path;
import jakarta.ws.rs.PathParam;
import jakarta.ws.rs.Produces;
import jakarta.ws.rs.core.MediaType;
import jakarta.ws.rs.core.Response;
import jakarta.ws.rs.core.Response.Status;

import java.util.Arrays;

@Path("/modalidades")
@Produces(MediaType.APPLICATION_JSON)
@Consumes(MediaType.APPLICATION_JSON)
public class ModalidadeResource {

    @GET
    public EnumResponseDTO[] buscarTodos() {
        return Arrays.stream(Modalidade.values())
                .map(m -> new EnumResponseDTO(m.getId(), m.getNome()))
                .toArray(EnumResponseDTO[]::new);
    }

    @GET
    @Path("/{id}")
    public Response encontrarPorId(@PathParam("id") String id){
        long valorId;
        try {
            valorId = Long.parseLong(id);
        } catch (NumberFormatException e) {
            return Response.status(Status.BAD_REQUEST).build();
        }

        Modalidade modalidade = Modalidade.valueOf(valorId);
        if (modalidade == null) {
            return Response.status(Status.NOT_FOUND).build();
        }

        return Response.ok(new EnumResponseDTO(modalidade.getId(), modalidade.getNome())).build();
    }
    
}

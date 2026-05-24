package br.unitins.resource;

import br.unitins.model.Movimentacao;
import br.unitins.dto.MovimentacaoRequestDTO;
import br.unitins.dto.MovimentacaoResponseDTO;
import br.unitins.mapper.MovimentacaoMapper;
import br.unitins.service.MovimentacaoServiceImpl;

import java.util.List;
import jakarta.ws.rs.Produces;
import jakarta.inject.Inject;
import jakarta.ws.rs.Consumes;
import jakarta.ws.rs.GET;
import jakarta.ws.rs.POST;
import jakarta.ws.rs.Path;
import jakarta.ws.rs.PathParam;
import jakarta.ws.rs.core.MediaType;
import jakarta.ws.rs.core.Response;
import jakarta.ws.rs.core.Response.Status;

@Path("/movimentacoes")
@Produces(MediaType.APPLICATION_JSON)
@Consumes(MediaType.APPLICATION_JSON)
public class MovimentacaoResource {
    
    @Inject
    MovimentacaoServiceImpl service;

    @POST
    public Response incluir (MovimentacaoRequestDTO dto) {
        Movimentacao mov = service.create(MovimentacaoMapper.toEntity(dto));
        return Response.status(Status.CREATED)
            .entity(MovimentacaoMapper.toResponseDTO(mov))
            .build();
    }

    @GET
    public List<MovimentacaoResponseDTO> buscarTodos() {
        return service.findAll()
                .stream()
                .map(e -> MovimentacaoMapper.toResponseDTO(e))
                .toList();
    }

    @GET
    @Path("/{id}")
    public MovimentacaoResponseDTO encontrarPorId(@PathParam("id") long id) {
        return MovimentacaoMapper.toResponseDTO(service.findById(id));

    }
    
}

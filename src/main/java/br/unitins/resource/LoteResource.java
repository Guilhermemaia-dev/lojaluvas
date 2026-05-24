package br.unitins.resource;

import br.unitins.mapper.LoteMapper;
import br.unitins.model.Lote;

import java.util.List;

import br.unitins.dto.LoteRequestDTO;
import br.unitins.dto.LoteResponseDTO;
import br.unitins.service.LoteService;
import jakarta.inject.Inject;
import jakarta.ws.rs.Consumes;
import jakarta.ws.rs.GET;
import jakarta.ws.rs.POST;
import jakarta.ws.rs.Path;
import jakarta.ws.rs.Produces;
import jakarta.ws.rs.core.MediaType;
import jakarta.ws.rs.core.Response;
import jakarta.ws.rs.core.Response.Status;

@Path("/lotes")
@Produces(MediaType.APPLICATION_JSON)
@Consumes(MediaType.APPLICATION_JSON)
public class LoteResource {
    
    @Inject
    LoteService service;

    @POST
    public Response incluir(LoteRequestDTO dto) {
        Lote lote = service.create(LoteMapper.toEntity(dto));
        return Response.status(Status.CREATED)
            .entity(LoteMapper.toResponseDTO(lote))
            .build();
    }

    @GET
    public List<LoteResponseDTO> buscarTodos() {
        return service.findAll()
            .stream()
            .map(LoteMapper::toResponseDTO)
            .toList();
    }
}

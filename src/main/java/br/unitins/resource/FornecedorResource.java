package br.unitins.resource;

import java.util.List;

import br.unitins.dto.FornecedorRequestDTO;
import br.unitins.dto.FornecedorResponseDTO;
import br.unitins.mapper.FornecedorMapper;
import br.unitins.model.Fornecedor;
import br.unitins.service.FornecedorService;

import jakarta.inject.Inject;
import jakarta.ws.rs.*;
import jakarta.ws.rs.core.MediaType;
import jakarta.ws.rs.core.Response;
import jakarta.ws.rs.core.Response.Status;

@Path("/fornecedores")
@Produces(MediaType.APPLICATION_JSON)
@Consumes(MediaType.APPLICATION_JSON)
public class FornecedorResource {

    @Inject
    FornecedorService service;

    @POST
    public Response incluir(FornecedorRequestDTO dto) {
        Fornecedor fornecedor = service.create(FornecedorMapper.toEntity(dto));
        return Response.status(Status.CREATED)
                .entity(FornecedorMapper.toResponseDTO(fornecedor))
                .build();
    }

    @GET
    public List<FornecedorResponseDTO> buscarTodos() {
        return service.findAll()
                .stream()
                .map(FornecedorMapper::toResponseDTO)
                .toList();
    }

    @GET
    @Path("/{id}")
    public FornecedorResponseDTO buscarPorId(@PathParam("id") Long id) {
        return FornecedorMapper.toResponseDTO(service.findById(id));
    }

    @PUT
    @Path("/{id}")
    public Response atualizar(@PathParam("id") Long id, FornecedorRequestDTO dto) {
        service.update(id, dto);
        return Response.ok().build();
    }

    @DELETE
    @Path("/{id}")
    public Response deletar(@PathParam("id") Long id) {
        service.delete(id);
        return Response.ok().build();
    }
}
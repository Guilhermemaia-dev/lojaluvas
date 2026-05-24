package br.unitins.resource;

import java.util.List;

import br.unitins.dto.MarcaRequestDTO;
import br.unitins.dto.MarcaResponseDTO;
import br.unitins.mapper.MarcaMapper;
import br.unitins.model.Marca;
import br.unitins.service.MarcaService;

import jakarta.inject.Inject;
import jakarta.ws.rs.*;
import jakarta.ws.rs.core.MediaType;
import jakarta.ws.rs.core.Response;
import jakarta.ws.rs.core.Response.Status;

@Path("/marcas")
@Produces(MediaType.APPLICATION_JSON)
@Consumes(MediaType.APPLICATION_JSON)
public class MarcaResource {

    @Inject
    MarcaService service;

    @POST
    public Response incluir(MarcaRequestDTO dto) {
        Marca marca = service.create(dto);
        return Response.status(Status.CREATED)
                .entity(MarcaMapper.toResponseDTO(marca))
                .build();
    }

    @GET
    public List<MarcaResponseDTO> buscarTodos() {
        return service.findAll()
                .stream()
                .map(m -> MarcaMapper.toResponseDTO(m))
                .toList();
    }

    @GET
    @Path("/{id}")
    public MarcaResponseDTO encontrarPorId(@PathParam("id") Long id) {
        return MarcaMapper.toResponseDTO(service.findById(id));
    }

    @GET
    @Path("/find/{nome}")
    public Response encontrarPorNome(@PathParam("nome") String nome) {

        List<MarcaResponseDTO> lista = service.findByNome(nome)
                .stream()
                .map(m -> MarcaMapper.toResponseDTO(m))
                .toList();

        return Response.ok(lista).build();
    }

    @DELETE
    @Path("/{id}")
    public Response deletar(@PathParam("id") Long id) {
        service.delete(id);
        return Response.ok().build();
    }

    @PUT
    @Path("/{id}")
    public Response atualizar(@PathParam("id") Long id, MarcaRequestDTO dto) {
        service.update(id, dto);
        return Response.ok().build();
    }
}
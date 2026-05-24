package br.unitins.resource;

import java.util.List;

import br.unitins.dto.LuvaRequestDTO;
import br.unitins.dto.LuvaResponseDTO;
import br.unitins.mapper.LuvaMapper;
import br.unitins.model.Luva;
import br.unitins.service.LuvaServiceImpl;

import jakarta.inject.Inject;
import jakarta.transaction.Transactional;
import jakarta.ws.rs.Consumes;
import jakarta.ws.rs.DELETE;
import jakarta.ws.rs.GET;
import jakarta.ws.rs.POST;
import jakarta.ws.rs.PUT;
import jakarta.ws.rs.Path;
import jakarta.ws.rs.PathParam;
import jakarta.ws.rs.Produces;
import jakarta.ws.rs.core.MediaType;
import jakarta.ws.rs.core.Response;
import jakarta.ws.rs.core.Response.Status;


@Path("/luvas")
@Produces(MediaType.APPLICATION_JSON)
@Consumes(MediaType.APPLICATION_JSON)
public class LuvaResource {

    @Inject
    LuvaServiceImpl service;

    @POST
    @Transactional
    public Response incluir(LuvaRequestDTO dto) {
        Luva luva = service.create(dto);
        return Response.status(Status.CREATED).entity(LuvaMapper.toResponseDTO(luva)).build();

    }

    @GET
    public List<LuvaResponseDTO> buscarTodos() {
        return service.findAll()
                .stream()
                .map(e -> LuvaMapper.toResponseDTO(e))
                .toList();
    }

    @GET
    @Path("/{id}")
    public LuvaResponseDTO encontrarPorId(@PathParam("id") long id) {
        return LuvaMapper.toResponseDTO(service.findById(id));

    }

    @GET
    @Path("/find/{marca}")
    public List<LuvaResponseDTO> encontrarPorMarca(@PathParam("marca") String marca) {
        return service.findByMarca(marca)
                .stream()
                .map(e -> LuvaMapper.toResponseDTO(e))
                .toList();
    }

    @PUT
    @Path("/{id}")
    public Response atualizar(@PathParam("id") long id, LuvaRequestDTO luva) {
        service.update(id, luva);
        return Response.ok().build();   
    }

    @DELETE
    @Path("/{id}")
    public Response remover(@PathParam("id") long id) {
        service.delete(id);
        return Response.ok().build();
    }
}

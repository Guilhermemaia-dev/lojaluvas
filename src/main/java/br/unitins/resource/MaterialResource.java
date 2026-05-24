package br.unitins.resource;

import java.util.List;

import br.unitins.dto.MaterialRequestDTO;
import br.unitins.dto.MaterialResponseDTO;
import br.unitins.mapper.MaterialMapper;
import br.unitins.model.Material;
import br.unitins.service.MaterialService;
import jakarta.inject.Inject;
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

@Path("/materiais")
@Produces(MediaType.APPLICATION_JSON)
@Consumes(MediaType.APPLICATION_JSON)
public class MaterialResource {

    @Inject
    MaterialService service;   

    @POST 
    public Response incluir(MaterialRequestDTO dto) {
        Material material = service.create(MaterialMapper.toEntity(dto));
        return Response.status(Status.CREATED)
                .entity(MaterialMapper.toResponseDTO(material))
                .build();
    }

    @GET
    public List<MaterialResponseDTO> buscarTodos() {
        return service.findAll()
                .stream()
                .map(m -> MaterialMapper.toResponseDTO(m))
                .toList();
    }

    @GET
    @Path("/{id}")
    public MaterialResponseDTO encontrarPorId(@PathParam("id") Long id) {
        return MaterialMapper.toResponseDTO(service.findById(id));
    }

    @DELETE
    @Path("/{id}")
    public Response deletar(@PathParam("id") Long id) {
        service.delete(id);
        return Response.noContent().build();
    }
    @PUT
    @Path("/{id}")
    public Response atualizar(@PathParam("id") Long id, MaterialRequestDTO dto) {
        service.update(id, dto);
        return Response.ok().build();
    }
}

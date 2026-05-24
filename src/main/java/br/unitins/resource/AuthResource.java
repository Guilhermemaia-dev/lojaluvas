package br.unitins.resource;

import java.security.Principal;
import java.util.Map;

import org.eclipse.microprofile.openapi.annotations.Operation;
import org.eclipse.microprofile.openapi.annotations.responses.APIResponse;
import org.eclipse.microprofile.openapi.annotations.media.Content;
import org.eclipse.microprofile.openapi.annotations.media.ExampleObject;
import org.eclipse.microprofile.openapi.annotations.media.Schema;
import org.eclipse.microprofile.openapi.annotations.tags.Tag;

import br.unitins.dto.AuthRequestDTO;
import br.unitins.dto.AuthResponseDTO;
import br.unitins.service.AuthService;
import jakarta.inject.Inject;
import jakarta.validation.Valid;
import jakarta.ws.rs.Consumes;
import jakarta.ws.rs.GET;
import jakarta.ws.rs.POST;
import jakarta.ws.rs.Path;
import jakarta.ws.rs.Produces;
import jakarta.ws.rs.core.Context;
import jakarta.ws.rs.core.MediaType;
import jakarta.ws.rs.core.Response;
import jakarta.ws.rs.core.SecurityContext;

@Path("/auth")
@Tag(name = "Autenticação")
@Produces(MediaType.APPLICATION_JSON)
@Consumes(MediaType.APPLICATION_JSON)
public class AuthResource {

    @Inject
    AuthService authService;

    @POST
    @Path("/login")
    @Operation(summary = "Efetua login e retorna token JWT")
    public Response login(@Valid AuthRequestDTO dto) {
        AuthResponseDTO response = authService.login(dto);
        return Response.ok(response).build();
    }

    @GET
    @Path("/verify")
    @Operation(summary = "Verifica se o token JWT é válido e retorna o login autenticado")
    @APIResponse(responseCode = "200", description = "Usuário autenticado",
            content = @Content(mediaType = MediaType.APPLICATION_JSON,
                    schema = @Schema(implementation = java.util.Map.class),
                    examples = @ExampleObject(value = "{\"login\":\"usuario\"}")))
    @APIResponse(responseCode = "401", description = "Token inválido ou não informado")
    public Response verify(@Context SecurityContext securityContext) {
        Principal principal = securityContext.getUserPrincipal();
        if (principal == null) {
            return Response.status(Response.Status.UNAUTHORIZED)
                    .entity(Map.of("error", "Token inválido ou não informado"))
                    .build();
        }
        return Response.ok(Map.of("login", principal.getName())).build();
    }
}

package br.unitins.resource;

import java.util.List;

import static org.hamcrest.Matchers.is;
import static org.hamcrest.Matchers.isEmptyString;
import org.junit.jupiter.api.Test;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.ArgumentMatchers.eq;
import static org.mockito.Mockito.doNothing;
import static org.mockito.Mockito.doReturn;

import br.unitins.model.Marca;
import br.unitins.service.MarcaService;
import io.quarkus.test.junit.QuarkusTest;
import io.quarkus.test.junit.mockito.InjectSpy;
import static io.restassured.RestAssured.given;
import static io.restassured.http.ContentType.JSON;

@QuarkusTest
class MarcaResourceTest {

    @InjectSpy
    MarcaService service;

    @Test
    void testIncluirMarcaHappyPath() {
        var marca = new Marca();
        marca.setId(1L);
        marca.setNome("Marca X");

        doReturn(marca).when(service).create(any());

        given()
                .contentType(JSON)
                .body("""
                        {"nome":"Marca X","idLuva":1}
                        """)
                .when().post("/marcas")
                .then()
                .statusCode(201)
                .body("id", is(1))
                .body("nome", is("Marca X"));
    }

    @Test
    void testBuscarTodosRetornaLista() {
        var marca = new Marca();
        marca.setId(1L);
        marca.setNome("Marca X");

        doReturn(List.of(marca)).when(service).findAll();

        given()
                .when().get("/marcas")
                .then()
                .statusCode(200)
                .body("size()", is(1))
                .body("[0].id", is(1))
                .body("[0].nome", is("Marca X"));
    }

    @Test
    void testBuscarPorIdRetornaMarca() {
        var marca = new Marca();
        marca.setId(1L);
        marca.setNome("Marca X");

        doReturn(marca).when(service).findById(1L);

        given()
                .when().get("/marcas/1")
                .then()
                .statusCode(200)
                .body("id", is(1))
                .body("nome", is("Marca X"));
    }

    @Test
    void testBuscarPorNomeRetornaLista() {
        var marca = new Marca();
        marca.setId(1L);
        marca.setNome("MarcaX");
        doReturn(List.of(marca)).when(service).findByNome(eq("MarcaX"));

        given()
                .when().get("/marcas/find/MarcaX")
                .then()
                .statusCode(200)
                .body("size()", is(1))
                .body("[0].nome", is("MarcaX"));
    }

    @Test
    void testAtualizarMarcaRetornaOk() {
        doNothing().when(service).update(eq(1L), any());

        given()
                .contentType(JSON)
                .body("""
                        {"nome":"Marca Alterada","idLuva":1}
                        """)
                .when().put("/marcas/1")
                .then()
                .statusCode(200)
                .body(isEmptyString());
    }

    @Test
    void testDeletarMarcaRetornaOk() {
        doNothing().when(service).delete(1L);

        given()
                .when().delete("/marcas/1")
                .then()
                .statusCode(200)
                .body(isEmptyString());
    }
}

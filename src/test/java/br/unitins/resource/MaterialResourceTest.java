package br.unitins.resource;

import java.util.List;

import static org.hamcrest.Matchers.is;
import static org.hamcrest.Matchers.isEmptyString;
import org.junit.jupiter.api.Test;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.ArgumentMatchers.eq;
import static org.mockito.Mockito.doNothing;
import static org.mockito.Mockito.doReturn;

import br.unitins.model.Material;
import br.unitins.service.MaterialService;
import io.quarkus.test.junit.QuarkusTest;
import io.quarkus.test.junit.mockito.InjectSpy;
import static io.restassured.RestAssured.given;
import static io.restassured.http.ContentType.JSON;

@QuarkusTest
class MaterialResourceTest {

    @InjectSpy
    MaterialService service;

    @Test
    void testIncluirMaterialHappyPath() {
        var material = new Material();
        material.setId(1L);
        material.setNome("Material Y");

        doReturn(material).when(service).create(any());

        given()
                .contentType(JSON)
                .body("""
                        {"nome":"Material Y"}
                        """)
                .when().post("/materiais")
                .then()
                .statusCode(201)
                .body("id", is(1))
                .body("nome", is("Material Y"));
    }

    @Test
    void testBuscarTodosRetornaLista() {
        var material = new Material();
        material.setId(1L);
        material.setNome("Material Y");

        doReturn(List.of(material)).when(service).findAll();

        given()
                .when().get("/materiais")
                .then()
                .statusCode(200)
                .body("size()", is(1))
                .body("[0].id", is(1))
                .body("[0].nome", is("Material Y"));
    }

    @Test
    void testBuscarPorIdRetornaMaterial() {
        var material = new Material();
        material.setId(1L);
        material.setNome("Material Y");

        doReturn(material).when(service).findById(1L);

        given()
                .when().get("/materiais/1")
                .then()
                .statusCode(200)
                .body("id", is(1))
                .body("nome", is("Material Y"));
    }

    @Test
    void testAtualizarMaterialRetornaOk() {
        doNothing().when(service).update(eq(1L), any());

        given()
                .contentType(JSON)
                .body("""
                        {"nome":"Material Alterado"}
                        """)
                .when().put("/materiais/1")
                .then()
                .statusCode(200)
                .body(isEmptyString());
    }

    @Test
    void testDeletarMaterialRetorna204() {
        doNothing().when(service).delete(1L);

        given()
                .when().delete("/materiais/1")
                .then()
                .statusCode(204)
                .body(isEmptyString());
    }
}

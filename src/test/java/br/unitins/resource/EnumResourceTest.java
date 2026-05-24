package br.unitins.resource;

import io.quarkus.test.junit.QuarkusTest;
import org.junit.jupiter.api.Test;

import static io.restassured.RestAssured.given;
import static org.hamcrest.Matchers.*;

@QuarkusTest
class EnumResourceTest {

    @Test
    void testBuscarTodasCorLuvaRetornaLista() {
        given()
                .when().get("/corluvas")
                .then()
                .statusCode(200)
                .body("size()", is(7))
                .body("[0].id", is(1))
                .body("[0].nome", is("PRETO"));
    }

    @Test
    void testBuscarCorLuvaPorIdRetornaValor() {
        given()
                .when().get("/corluvas/1")
                .then()
                .statusCode(200)
                .body("id", is(1))
                .body("nome", is("PRETO"));
    }

    @Test
    void testBuscarTodasModalidadesRetornaLista() {
        given()
                .when().get("/modalidades")
                .then()
                .statusCode(200)
                .body("size()", is(5))
                .body("[0].id", is(1))
                .body("[0].nome", is("Kickboxing"));
    }

    @Test
    void testBuscarModalidadePorIdRetornaValor() {
        given()
                .when().get("/modalidades/1")
                .then()
                .statusCode(200)
                .body("id", is(1))
                .body("nome", is("Kickboxing"));
    }

    @Test
    void testBuscarCorLuvaParametroInvalidoRetorna400() {
        given()
                .when().get("/corluvas/abc")
                .then()
                .statusCode(400);
    }

    @Test
    void testBuscarModalidadeParametroInvalidoRetorna400() {
        given()
                .when().get("/modalidades/abc")
                .then()
                .statusCode(400);
    }
}

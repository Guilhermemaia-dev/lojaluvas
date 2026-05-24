package br.unitins.resource;

import br.unitins.model.Fornecedor;
import br.unitins.service.FornecedorService;
import io.quarkus.test.junit.QuarkusTest;
import io.quarkus.test.junit.mockito.InjectSpy;
import jakarta.ws.rs.NotFoundException;
import org.junit.jupiter.api.Test;

import java.util.List;

import static io.restassured.RestAssured.given;
import static io.restassured.http.ContentType.JSON;
import static org.hamcrest.Matchers.is;
import static org.hamcrest.Matchers.isEmptyString;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.ArgumentMatchers.anyLong;
import static org.mockito.Mockito.doNothing;
import static org.mockito.Mockito.doReturn;
import static org.mockito.Mockito.doThrow;
import static org.mockito.Mockito.when;

@QuarkusTest
class FornecedorResourceTest {

    @InjectSpy
    FornecedorService service;

    @Test
    void testIncluirFornecedorHappyPath() {
        var fornecedor = new Fornecedor();
        fornecedor.setId(1L);
        fornecedor.setNome("Fornecedor A");
        fornecedor.setTelefone("1199999-9999");

        doReturn(fornecedor).when(service).create(any());

        given()
                .contentType(JSON)
                .body("""
                        {"nome":"Fornecedor A","telefone":"1199999-9999"}
                        """)
                .when().post("/fornecedores")
                .then()
                .statusCode(201)
                .body("id", is(1))
                .body("nome", is("Fornecedor A"))
                .body("telefone", is("1199999-9999"));
    }

    @Test
    void testBuscarTodosRetornaLista() {
        var fornecedor = new Fornecedor();
        fornecedor.setId(1L);
        fornecedor.setNome("Fornecedor A");
        fornecedor.setTelefone("1199999-9999");

        doReturn(List.of(fornecedor)).when(service).findAll();

        given()
                .when().get("/fornecedores")
                .then()
                .statusCode(200)
                .body("size()", is(1))
                .body("[0].id", is(1))
                .body("[0].nome", is("Fornecedor A"))
                .body("[0].telefone", is("1199999-9999"));
    }

    @Test
    void testBuscarPorIdExistenteRetornaFornecedor() {
        var fornecedor = new Fornecedor();
        fornecedor.setId(1L);
        fornecedor.setNome("Fornecedor A");
        fornecedor.setTelefone("1199999-9999");

        doReturn(fornecedor).when(service).findById(1L);

        given()
                .when().get("/fornecedores/1")
                .then()
                .statusCode(200)
                .body("id", is(1))
                .body("nome", is("Fornecedor A"))
                .body("telefone", is("1199999-9999"));
    }

    @Test
    void testBuscarPorIdInexistenteRetorna404() {
        doThrow(new NotFoundException()).when(service).findById(99L);

        given()
                .when().get("/fornecedores/99")
                .then()
                .statusCode(404);
    }

    @Test
    void testBuscarPorIdParametroInvalidoRetorna404() {
        given()
                .when().get("/fornecedores/abc")
                .then()
                .statusCode(404);
    }

    @Test
    void testAtualizarFornecedorRetornaOk() {
        doNothing().when(service).update(anyLong(), any());

        given()
                .contentType(JSON)
                .body("""
                        {"nome":"Fornecedor Alterado","telefone":"1198888-8888"}
                        """)
                .when().put("/fornecedores/1")
                .then()
                .statusCode(200)
                .body(isEmptyString());
    }

    @Test
    void testDeletarFornecedorRetornaOk() {
        doNothing().when(service).delete(1L);

        given()
                .when().delete("/fornecedores/1")
                .then()
                .statusCode(200)
                .body(isEmptyString());
    }

    @Test
    void testIncluirFornecedorServiceErrorRetorna500() {
        doThrow(new RuntimeException("erro interno")).when(service).create(any());

        given()
                .contentType(JSON)
                .body("""
                        {"nome":"Fornecedor A","telefone":"1199999-9999"}
                        """)
                .when().post("/fornecedores")
                .then()
                .statusCode(500);
    }
}

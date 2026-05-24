package br.unitins.resource;

import br.unitins.model.Fornecedor;
import br.unitins.model.Item;
import br.unitins.model.Lote;
import br.unitins.service.LoteService;
import io.quarkus.test.junit.QuarkusTest;
import io.quarkus.test.junit.mockito.InjectSpy;
import org.junit.jupiter.api.Test;

import java.time.LocalDate;
import java.util.List;

import static io.restassured.RestAssured.given;
import static io.restassured.http.ContentType.JSON;
import static org.hamcrest.Matchers.is;
import static org.hamcrest.Matchers.isEmptyString;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.doReturn;
import static org.mockito.Mockito.doThrow;
import static org.mockito.Mockito.mock;
import static org.mockito.Mockito.when;

@QuarkusTest
class LoteResourceTest {

    @InjectSpy
    LoteService service;

    @Test
    void testIncluirLoteHappyPath() {
        var produto = mock(Item.class);
        when(produto.getId()).thenReturn(10L);

        var fornecedor = new Fornecedor();
        fornecedor.setId(20L);

        var lote = new Lote();
        lote.setId(1L);
        lote.setDataEntrada(LocalDate.of(2025, 1, 1));
        lote.setQuantidadeInicial(100);
        lote.setProduto(produto);
        lote.setFornecedor(fornecedor);

        doReturn(lote).when(service).create(any());

        given()
                .contentType(JSON)
                .body("""
                        {"dataEntrada":"2025-01-01","quantidadeInicial":100,"produtoId":10,"fornecedorId":20}
                        """)
                .when().post("/lotes")
                .then()
                .statusCode(201)
                .body("id", is(1))
                .body("dataEntrada", is("2025-01-01"))
                .body("quantidadeInicial", is(100))
                .body("produtoId", is(10))
                .body("fornecedorId", is(20));
    }

    @Test
    void testBuscarTodosRetornaLista() {
        var produto = mock(Item.class);
        when(produto.getId()).thenReturn(10L);

        var fornecedor = new Fornecedor();
        fornecedor.setId(20L);

        var lote = new Lote();
        lote.setId(1L);
        lote.setDataEntrada(LocalDate.of(2025, 1, 1));
        lote.setQuantidadeInicial(100);
        lote.setProduto(produto);
        lote.setFornecedor(fornecedor);

        doReturn(List.of(lote)).when(service).findAll();

        given()
                .when().get("/lotes")
                .then()
                .statusCode(200)
                .body("size()", is(1))
                .body("[0].id", is(1))
                .body("[0].dataEntrada", is("2025-01-01"))
                .body("[0].quantidadeInicial", is(100))
                .body("[0].produtoId", is(10))
                .body("[0].fornecedorId", is(20));
    }

    @Test
    void testIncluirLoteJsonInvalidoRetorna400() {
        given()
                .contentType(JSON)
                .body("{invalid-json}")
                .when().post("/lotes")
                .then()
                .statusCode(400);
    }

    @Test
    void testBuscarTodosServiceErrorRetorna500() {
        doThrow(new RuntimeException("erro interno")).when(service).findAll();

        given()
                .when().get("/lotes")
                .then()
                .statusCode(500);
    }
}

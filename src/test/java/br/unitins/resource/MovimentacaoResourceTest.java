package br.unitins.resource;

import java.util.List;

import static org.hamcrest.Matchers.is;
import org.junit.jupiter.api.Test;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.doReturn;
import static org.mockito.Mockito.doThrow;

import br.unitins.model.Estoque;
import br.unitins.model.Movimentacao;
import br.unitins.model.TipoMovimentacao;
import br.unitins.service.MovimentacaoServiceImpl;
import io.quarkus.test.junit.QuarkusTest;
import io.quarkus.test.junit.mockito.InjectSpy;
import static io.restassured.RestAssured.given;
import static io.restassured.http.ContentType.JSON;

@QuarkusTest
class MovimentacaoResourceTest {

    @InjectSpy
    MovimentacaoServiceImpl service;

    @Test
    void testIncluirMovimentacaoHappyPath() {
        var estoque = new Estoque();
        estoque.setId(10L);

        var movimentacao = new Movimentacao();
        movimentacao.setId(1L);
        movimentacao.setQuantidade(5);
        movimentacao.setTipo(TipoMovimentacao.ENTRADA);
        movimentacao.setEstoque(estoque);

        doReturn(movimentacao).when(service).create(any());

        given()
                .contentType(JSON)
                .body("""
                        {"quantidade":5,"tipo":"ENTRADA","estoqueId":10}
                        """)
                .when().post("/movimentacoes")
                .then()
                .statusCode(201)
                .body("id", is(1))
                .body("quantidade", is(5))
                .body("tipo", is("ENTRADA"))
                .body("estoqueId", is(10));
    }

    @Test
    void testBuscarTodosRetornaLista() {
        var estoque = new Estoque();
        estoque.setId(10L);

        var movimentacao = new Movimentacao();
        movimentacao.setId(1L);
        movimentacao.setQuantidade(5);
        movimentacao.setTipo(TipoMovimentacao.ENTRADA);
        movimentacao.setEstoque(estoque);

        doReturn(List.of(movimentacao)).when(service).findAll();

        given()
                .when().get("/movimentacoes")
                .then()
                .statusCode(200)
                .body("size()", is(1))
                .body("[0].id", is(1))
                .body("[0].quantidade", is(5))
                .body("[0].tipo", is("ENTRADA"))
                .body("[0].estoqueId", is(10));
    }

    @Test
    void testBuscarPorIdInvalidoRetorna404() {
        given()
                .when().get("/movimentacoes/abc")
                .then()
                .statusCode(404);
    }

    @Test
    void testBuscarPorIdInexistenteRetorna404() {
        doThrow(new jakarta.ws.rs.NotFoundException()).when(service).findById(99L);

        given()
                .when().get("/movimentacoes/99")
                .then()
                .statusCode(404);
    }
}

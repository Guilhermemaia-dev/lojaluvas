package br.unitins.resource;

import java.util.List;

import static org.hamcrest.Matchers.is;
import static org.hamcrest.Matchers.isEmptyString;
import org.junit.jupiter.api.Test;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.ArgumentMatchers.eq;
import static org.mockito.Mockito.doNothing;
import static org.mockito.Mockito.doReturn;

import br.unitins.model.CorLuva;
import br.unitins.model.Luva;
import br.unitins.model.Marca;
import br.unitins.model.Material;
import br.unitins.model.Modalidade;
import br.unitins.service.LuvaServiceImpl;
import io.quarkus.test.junit.QuarkusTest;
import io.quarkus.test.junit.mockito.InjectSpy;
import static io.restassured.RestAssured.given;
import static io.restassured.http.ContentType.JSON;

@QuarkusTest
class LuvaResourceTest {

    @InjectSpy
    LuvaServiceImpl service;

    @Test
    void testIncluirLuvaHappyPath() {
        var marca = new Marca();
        marca.setId(2L);
        marca.setNome("Marca X");

        var material = new Material();
        material.setId(3L);
        material.setNome("Material Y");

        var luva = new Luva();
        luva.setId(1L);
        luva.setCorLuva(CorLuva.PRETO);
        luva.setTamanho("M");
        luva.setTipo("Treino");
        luva.setMarca(marca);
        luva.setMaterial(material);
        luva.setModalidade(Modalidade.MMA);

        doReturn(luva).when(service).create(any());

        given()
                .contentType(JSON)
                .body("""
                        {"corLuva":"PRETO","tamanho":"M","tipo":"Treino","marcaId":2,"materialId":3,"modalidade":"MMA"}
                        """)
                .when().post("/luvas")
                .then()
                .statusCode(201)
                .body("id", is(1))
                .body("corLuva", is("PRETO"))
                .body("tamanho", is("M"))
                .body("tipo", is("Treino"))
                .body("marca", is("Marca X"))
                .body("material", is("Material Y"))
                .body("modalidade", is("MMA"));
    }

    @Test
    void testBuscarTodosRetornaLista() {
        var marca = new Marca();
        marca.setId(2L);
        marca.setNome("Marca X");

        var material = new Material();
        material.setId(3L);
        material.setNome("Material Y");

        var luva = new Luva();
        luva.setId(1L);
        luva.setCorLuva(CorLuva.PRETO);
        luva.setTamanho("M");
        luva.setTipo("Treino");
        luva.setMarca(marca);
        luva.setMaterial(material);
        luva.setModalidade(Modalidade.MMA);

        doReturn(List.of(luva)).when(service).findAll();

        given()
                .when().get("/luvas")
                .then()
                .statusCode(200)
                .body("size()", is(1))
                .body("[0].id", is(1))
                .body("[0].corLuva", is("PRETO"))
                .body("[0].tamanho", is("M"))
                .body("[0].tipo", is("Treino"))
                .body("[0].marca", is("Marca X"))
                .body("[0].material", is("Material Y"))
                .body("[0].modalidade", is("MMA"));
    }

    @Test
    void testBuscarPorIdRetornaLuva() {
        var marca = new Marca();
        marca.setId(2L);
        marca.setNome("Marca X");

        var material = new Material();
        material.setId(3L);
        material.setNome("Material Y");

        var luva = new Luva();
        luva.setId(1L);
        luva.setCorLuva(CorLuva.PRETO);
        luva.setTamanho("M");
        luva.setTipo("Treino");
        luva.setMarca(marca);
        luva.setMaterial(material);
        luva.setModalidade(Modalidade.MMA);

        doReturn(luva).when(service).findById(1L);

        given()
                .when().get("/luvas/1")
                .then()
                .statusCode(200)
                .body("id", is(1))
                .body("corLuva", is("PRETO"))
                .body("tamanho", is("M"));
    }

    @Test
    void testBuscarPorMarcaRetornaLista() {
        var marca = new Marca();
        marca.setId(2L);
        marca.setNome("Marca X");

        var material = new Material();
        material.setId(3L);
        material.setNome("Material Y");

        var luva = new Luva();
        luva.setId(1L);
        luva.setCorLuva(CorLuva.PRETO);
        luva.setTamanho("M");
        luva.setTipo("Treino");
        luva.setMarca(marca);
        luva.setMaterial(material);
        luva.setModalidade(Modalidade.MMA);

        doReturn(List.of(luva)).when(service).findByMarca(any());

        given()
                .when().get("/luvas/find/MarcaX")
                .then()
                .statusCode(200)
                .body("size()", is(1))
                .body("[0].id", is(1));
    }

    @Test
    void testAtualizarLuvaRetornaOk() {
        doNothing().when(service).update(eq(1L), any());

        given()
                .contentType(JSON)
                .body("""
                        {"corLuva":"PRETO","tamanho":"M","tipo":"Treino","marcaId":2,"materialId":3,"modalidade":"MMA"}
                        """)
                .when().put("/luvas/1")
                .then()
                .statusCode(200)
                .body(isEmptyString());
    }

    @Test
    void testRemoverLuvaRetornaOk() {
        doNothing().when(service).delete(1L);

        given()
                .when().delete("/luvas/1")
                .then()
                .statusCode(200)
                .body(isEmptyString());
    }
}

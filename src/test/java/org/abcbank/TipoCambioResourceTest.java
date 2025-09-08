package org.abcbank;

import io.quarkus.test.junit.QuarkusTest;
import org.junit.jupiter.api.Test;

import static io.restassured.RestAssured.given;
import static org.hamcrest.CoreMatchers.notNullValue;

@QuarkusTest
class TipoCambioResourceTest {
    @Test
    void testConsultarTipoCambio() {
        given()
                .queryParam("dni", "46258040")
                .when().get("/tipo-cambio")
                .then()
                .statusCode(200)
                .body(notNullValue());
    }

}
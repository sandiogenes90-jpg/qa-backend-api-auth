package api.auth

import api.BaseApiTest
import io.restassured.RestAssured.given
import io.restassured.module.jsv.JsonSchemaValidator.matchesJsonSchemaInClasspath
import org.junit.jupiter.api.Test

class AuthContractTest : BaseApiTest() {

    @Test
    fun `should match auth contract schema`() {
        given()
            .contentType("application/json")
            .body(
                """
                {
                  "username": "admin",
                  "password": "123"
                }
                """.trimIndent()
            )
        .`when`()
            .post("/auth")
        .then()
            .statusCode(200)
            .body(matchesJsonSchemaInClasspath("contracts/auth.schema.json"))
    }
}


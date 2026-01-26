package api.auth

import io.restassured.RestAssured.given
import io.restassured.module.jsv.JsonSchemaValidator.matchesJsonSchemaInClasspath
import org.junit.jupiter.api.Test

class AuthContractTest {

    @Test
    fun `should match auth contract schema`() {
        given()
            .baseUri("http://localhost:3000")
            .contentType("application/json")
            .body(
                """
                {
                  "email": "test@test.com",
                  "password": "123456"
                }
                """.trimIndent()
            )
        .`when`()
            .post("/login")
        .then()
            .statusCode(200)
            .body(matchesJsonSchemaInClasspath("contracts/auth.schema.json"))
    }
}

package api.auth

import io.restassured.RestAssured.given
import org.hamcrest.Matchers.notNullValue
import org.junit.jupiter.api.Test

class LoginTest {

    @Test
    fun `deve_realizar_login_com_sucesso_e_retornar_token`() {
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
            .body("token", notNullValue())
    }
}

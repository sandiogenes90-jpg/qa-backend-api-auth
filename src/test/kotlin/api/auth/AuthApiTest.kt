package api.auth

import org.junit.jupiter.api.Disabled
import api.BaseApiTest
import io.restassured.http.ContentType
import io.restassured.RestAssured.given
import org.hamcrest.Matchers.notNullValue
import org.junit.jupiter.api.Test

class AuthApiTest : BaseApiTest() {

    @Disabled("Auth business rules not implemented in fake API yet")
    @Test
    fun `should return 401 when credentials are invalid`() {
        given()
            .contentType(ContentType.JSON)
            .body(
                """
                {
                  "username": "wrong",
                  "password": "wrong"
                }
                """
            )
        .`when`()
            .post("/auth/login")
        .then()
            .statusCode(401)
    }

    @Disabled("Auth business rules not implemented in fake API yet")
    @Test
    fun `should return token when credentials are valid`() {
        given()
            .contentType(ContentType.JSON)
            .body(
                """
                {
                  "username": "admin",
                  "password": "123"
                }
                """
            )
        .`when`()
            .post("/auth/login")
        .then()
            .statusCode(200)
            .contentType(ContentType.JSON)
            .body("token", notNullValue())
    }
}


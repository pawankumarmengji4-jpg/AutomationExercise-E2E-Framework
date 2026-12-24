package testCases.petstore.testcases;

import static io.restassured.RestAssured.given;
import static org.hamcrest.Matchers.equalTo;
import static org.hamcrest.Matchers.notNullValue;

import java.util.HashMap;
import java.util.Map;

import org.testng.annotations.Test;

import io.restassured.response.Response;

public class AuthHeaderTest {

    @Test
    public void testTokenInHeader() {
        Map<String, String> loginBody = new HashMap<>();
        loginBody.put("username", "emilys");
        loginBody.put("password", "emilyspass");

        Response loginResponse = given()
                .baseUri("https://dummyjson.com")
                .contentType("application/json")
                .body(loginBody)
                .when()
                .post("/auth/login");

        loginResponse.then()
            .statusCode(200)
            .log().all();

        String token = loginResponse.jsonPath().getString("accessToken");
        System.out.println("Token mila: " + token);

        Response meResponse = given()
                .baseUri("https://dummyjson.com")
                .header("Authorization", "Bearer " + token)
                .when()
                .get("/auth/me");

        meResponse.then()
            .statusCode(200)
            .body("username", equalTo("emilys"))
            .body("email", notNullValue())
            .log().all();
    }
}
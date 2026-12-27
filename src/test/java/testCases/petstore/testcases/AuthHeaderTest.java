package testCases.petstore.testcases;

import static io.restassured.RestAssured.given;
import static org.hamcrest.Matchers.equalTo;

import org.testng.annotations.BeforeClass;
import org.testng.annotations.Test;

import api.auth.TokenManager;
import io.restassured.http.ContentType;
import utilities.ReadConfig;

public class AuthHeaderTest {

    private String baseUrl;

    @BeforeClass
    public void setUp() {
        baseUrl = ReadConfig.getProperty("auth_base_url");
        TokenManager.clearToken();
    }

    @Test(priority = 1)
    public void validTokenShouldReturnCurrentUser() {
        String token = TokenManager.getOrFetchToken();

        given()
                .baseUri(baseUrl)
                .header("Authorization", "Bearer " + token)
                .contentType(ContentType.JSON)
            .when()
                .get("/auth/me")
            .then()
                .statusCode(200)
                .body("username", equalTo(ReadConfig.getProperty("auth_username")));
    }

    @Test(priority = 2)
    public void tokenShouldBeReusedFromCache() {
        String first = TokenManager.getOrFetchToken();
        String second = TokenManager.getOrFetchToken();
        org.testng.Assert.assertEquals(second, first);
    }

    @Test(priority = 3)
    public void missingTokenShouldReturn401() {
        given()
                .baseUri(baseUrl)
                .contentType(ContentType.JSON)
            .when()
                .get("/auth/me")
            .then()
                .statusCode(401);
    }

    @Test(priority = 4)
    public void invalidTokenShouldReturn401() {
        given()
                .baseUri(baseUrl)
                .header("Authorization", "Bearer invalid-token-123")
                .contentType(ContentType.JSON)
            .when()
                .get("/auth/me")
            .then()
                .statusCode(401);
    }
}

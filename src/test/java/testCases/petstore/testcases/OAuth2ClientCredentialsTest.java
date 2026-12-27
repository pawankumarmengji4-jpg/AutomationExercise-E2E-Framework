package testCases.petstore.testcases;

import static io.restassured.RestAssured.given;
import static org.hamcrest.Matchers.equalTo;

import org.testng.Assert;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.Test;

import api.auth.OAuthTokenManager;
import io.restassured.http.ContentType;
import utilities.ReadConfig;

public class OAuth2ClientCredentialsTest {

    private String baseUrl;

    @BeforeClass
    public void setup() {
        baseUrl = ReadConfig.getProperty("oauth_base_url");
        OAuthTokenManager.clearToken();
    }

    @Test(priority = 1)
    public void validTokenShouldAccessProtectedApi() {
        String token = OAuthTokenManager.getOrFetchToken();

        given()
                .baseUri(baseUrl)
                .header("Authorization", "Bearer " + token)
                .contentType(ContentType.JSON)
                .when()
                .get("/api/test")
                .then()
                .statusCode(200)
                .body("find { it.type == 'client_id' }.value", equalTo(ReadConfig.getProperty("oauth_client_id")))
                .body("find { it.type == 'scope' }.value", equalTo(ReadConfig.getProperty("oauth_scope")));
    }

    @Test(priority = 2)
    public void tokenShouldBeReusedFromCache() {
        String first = OAuthTokenManager.getOrFetchToken();
        String second = OAuthTokenManager.getOrFetchToken();
        Assert.assertEquals(second, first);
    }

    @Test(priority = 3)
    public void missingTokenShouldReturn401() {
        given()
                .baseUri(baseUrl)
                .contentType(ContentType.JSON)
                .when()
                .get("/api/test")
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
                .get("/api/test")
                .then()
                .statusCode(401);
    }
}

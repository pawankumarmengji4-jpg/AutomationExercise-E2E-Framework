package api.auth;

import static io.restassured.RestAssured.given;

import io.restassured.http.ContentType;
import io.restassured.response.Response;
import utilities.ReadConfig;

public class OAuthTokenManager {

    private static String token;
    private static long expiryEpochMillis;

    private OAuthTokenManager() {
    }

    public static synchronized String getOrFetchToken() {
        if (token != null && !token.isBlank()
                && System.currentTimeMillis() < expiryEpochMillis) {
            return token;
        }
        return fetchToken();
    }

    public static synchronized void clearToken() {
        token = null;
        expiryEpochMillis = 0;
    }

    private static String fetchToken() {
        Response response = given()
                .baseUri(ReadConfig.getProperty("oauth_base_url"))
                .contentType(ContentType.URLENC)
                .formParam("grant_type", "client_credentials")
                .formParam("client_id", ReadConfig.getProperty("oauth_client_id"))
                .formParam("client_secret", ReadConfig.getProperty("oauth_client_secret"))
                .formParam("scope", ReadConfig.getProperty("oauth_scope"))
                .when()
                .post("/connect/token")
                .then()
                .statusCode(200)
                .extract()
                .response();

        token = response.path("access_token");
        int expiresInSeconds = response.path("expires_in");

        if (token == null || token.isBlank()) {
            throw new IllegalStateException("OAuth token response had no access_token");
        }

        long bufferMillis = 10_000;
        expiryEpochMillis = System.currentTimeMillis()
                + (expiresInSeconds * 1000L) - bufferMillis;
        return token;
    }
}

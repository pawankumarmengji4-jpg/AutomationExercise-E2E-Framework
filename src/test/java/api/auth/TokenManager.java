package api.auth;

import static io.restassured.RestAssured.given;

import java.util.HashMap;
import java.util.Map;

import io.restassured.http.ContentType;
import utilities.ReadConfig;

public class TokenManager {

    private static String token;

    private TokenManager() {
    }

    public static synchronized void setToken(String newToken) {
        token = newToken;
    }

    public static synchronized String getToken() {
        return token;
    }

    public static synchronized boolean hasToken() {
        return token != null && !token.isBlank();
    }

    public static synchronized void clearToken() {
        token = null;
    }

    public static synchronized String getOrFetchToken() {
        if (hasToken()) {
            return token;
        }
        token = loginAndFetchToken();
        return token;
    }

    private static String loginAndFetchToken() {
        String baseUrl = ReadConfig.getProperty("auth_base_url");
        Map<String, String> body = new HashMap<>();
        body.put("username", ReadConfig.getProperty("auth_username"));
        body.put("password", ReadConfig.getProperty("auth_password"));

        String accessToken = given()
                .baseUri(baseUrl)
                .contentType(ContentType.JSON)
                .body(body)
            .when()
                .post("/auth/login")
            .then()
                .statusCode(200)
                .extract()
                .path("accessToken");

        if (accessToken == null || accessToken.isBlank()) {
            throw new IllegalStateException("Login succeeded but accessToken was empty");
        }
        return accessToken;
    }
}

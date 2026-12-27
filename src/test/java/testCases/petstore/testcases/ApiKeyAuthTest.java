package testCases.petstore.testcases;

import static io.restassured.RestAssured.given;

import org.testng.annotations.Test;

import utilities.ReadConfig;

public class ApiKeyAuthTest {

    private final String baseUrl = ReadConfig.getProperty("petstore_base_url");
    private final String apiKey = ReadConfig.getProperty("petstore_api_key");

    @Test(groups = { "api", "auth" })
    public void deletePetWithApiKey() {
        long petId = System.currentTimeMillis() % 1000000000L;

        String body = "{\"id\":" + petId
                + ",\"name\":\"apiKeyPet\",\"photoUrls\":[\"string\"],\"status\":\"available\"}";

        given()
            .baseUri(baseUrl)
            .contentType("application/json")
            .body(body)
        .when()
            .post("/pet")
        .then()
            .statusCode(200);

        given()
            .baseUri(baseUrl)
            .header("api_key", apiKey)
        .when()
            .delete("/pet/" + petId)
        .then()
            .statusCode(200);
    }
}

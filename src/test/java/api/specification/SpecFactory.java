package api.specification;

import static org.hamcrest.Matchers.equalTo;

import api.endpoints.Routes;
import io.restassured.builder.RequestSpecBuilder;
import io.restassured.builder.ResponseSpecBuilder;
import io.restassured.http.ContentType;
import io.restassured.specification.RequestSpecification;
import io.restassured.specification.ResponseSpecification;

public class SpecFactory {

    private static final String USER_AGENT =
        "Mozilla/5.0 (Windows NT 10.0; Win64; x64) AppleWebKit/537.36 (KHTML, like Gecko) Chrome/131.0.0.0 Safari/537.36";

    public static RequestSpecification formSpec() {
        return new RequestSpecBuilder()
                .setBaseUri(Routes.base_url)
                .setContentType(ContentType.URLENC)
                .addHeader("User-Agent", USER_AGENT)
                .addHeader("Accept", "application/json, text/plain, */*")
                .addHeader("Accept-Language", "en-US,en;q=0.9")
                .build();
    }

    public static RequestSpecification baseSpec() {
        return new RequestSpecBuilder()
                .setBaseUri(Routes.base_url)
                .addHeader("User-Agent", USER_AGENT)
                .addHeader("Accept", "application/json, text/plain, */*")
                .addHeader("Accept-Language", "en-US,en;q=0.9")
                .build();
    }

    public static RequestSpecification petstoreBaseSpec() {
        RequestSpecBuilder builder = new RequestSpecBuilder()
                .setBaseUri(testCases.petstore.endpoints.Routes.base_url)
                .setAccept(ContentType.JSON);

        if (api.auth.TokenManager.hasToken()) {
            builder.addHeader("Authorization", "Bearer " + api.auth.TokenManager.getToken());
        }

        return builder.build();
    }

    public static RequestSpecification jsonSpec() {
        RequestSpecBuilder builder = new RequestSpecBuilder()
                .setBaseUri(testCases.petstore.endpoints.Routes.base_url)
                .setAccept(ContentType.JSON)
                .setContentType(ContentType.JSON);

        if (api.auth.TokenManager.hasToken()) {
            builder.addHeader("Authorization", "Bearer " + api.auth.TokenManager.getToken());
        }

        return builder.build();
    }

    public static ResponseSpecification responseSpec(int expectedResponseCode) {
        return new ResponseSpecBuilder()
                .expectStatusCode(200)
                .expectBody("responseCode", equalTo(expectedResponseCode))
                .build();
    }

    public static ResponseSpecification petstoreResponseSpec() {
        return new ResponseSpecBuilder()
                .expectStatusCode(200)
                .expectContentType(ContentType.JSON)
                .build();
    }
    
}
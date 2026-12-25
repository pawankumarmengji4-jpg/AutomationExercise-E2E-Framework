package api.specification;

import static org.hamcrest.Matchers.equalTo;

import api.endpoints.Routes;
import io.restassured.builder.RequestSpecBuilder;
import io.restassured.builder.ResponseSpecBuilder;
import io.restassured.http.ContentType;
import io.restassured.specification.RequestSpecification;
import io.restassured.specification.ResponseSpecification;

public class SpecFactory {

    public static RequestSpecification formSpec() {
        return new RequestSpecBuilder()
                .setBaseUri(Routes.base_url)
                .setContentType(ContentType.URLENC)
                .build();
    }

    public static RequestSpecification baseSpec() {
        return new RequestSpecBuilder()
                .setBaseUri(Routes.base_url)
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
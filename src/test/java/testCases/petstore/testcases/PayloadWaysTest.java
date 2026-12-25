package testCases.petstore.testcases;

import static io.restassured.RestAssured.given;

import java.io.File;

import org.testng.annotations.Test;

import com.fasterxml.jackson.databind.ObjectMapper;
import com.fasterxml.jackson.databind.node.ObjectNode;

import api.specification.SpecFactory;
import io.restassured.response.Response;

public class PayloadWaysTest {

    @Test(priority = 1)
    public void testPayloadFromJsonObject() {
        ObjectNode body = new ObjectMapper().createObjectNode();
        body.put("id", 777002);
        body.put("username", "jsonobject.user99");
        body.put("firstName", "Json");
        body.put("lastName", "Object");
        body.put("email", "jsonobject99@example.com");
        body.put("password", "test123");
        body.put("phone", "8888888888");
        body.put("userStatus", 0);

        Response response = given()
                .spec(SpecFactory.jsonSpec())
                .body(body.toString())
                .when()
                .post("/PetstoreUser");

        response.then()
            .spec(SpecFactory.petstoreResponseSpec())
            .log().all();
    }

    @Test(priority = 2)
    public void testPayloadFromFile() {
        File payloadFile = new File(System.getProperty("PetstoreUser.dir") + "/src/test/resources/payload.json");

        Response response = given()
                .spec(SpecFactory.jsonSpec())
                .body(payloadFile)
                .when()
                .post("/PetstoreUser");

        response.then()
            .spec(SpecFactory.petstoreResponseSpec())
            .log().all();
    }
}
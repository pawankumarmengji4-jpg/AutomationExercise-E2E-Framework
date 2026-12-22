package testCases.api;

import static io.restassured.module.jsv.JsonSchemaValidator.matchesJsonSchemaInClasspath;
import static org.hamcrest.Matchers.equalTo;

import org.testng.annotations.Test;

import api.endpoints.UserEndpoints;
import api.payload.UserPayload;
import io.restassured.RestAssured;
import io.restassured.parsing.Parser;
import io.restassured.response.Response;
import utilities.FakerUtils;
import utilities.JsonUtil;

public class TC12_DeleteAccountTest {

    @Test
    public void testDeleteAccount() {

        RestAssured.registerParser("text/html", Parser.JSON);

        UserPayload payload = JsonUtil.getFirstUser();
        payload.setEmail(FakerUtils.getUniqueEmail());

        Response createResponse = UserEndpoints.createUser(payload);
        System.out.println("Create: " + createResponse.asString());

        createResponse.then()
            .statusCode(200)
            .body(matchesJsonSchemaInClasspath("schema/message.json"))
            .body("responseCode", equalTo(201))
            .body("message", equalTo("User created!"));

        Response response = UserEndpoints.deleteUser(payload.getEmail(), payload.getPassword());

        System.out.println(response.asString());

        response.then()
            .statusCode(200)
            .body(matchesJsonSchemaInClasspath("schema/message.json"))
            .body("responseCode", equalTo(200))
            .body("message", equalTo("Account deleted!"));
    }
}
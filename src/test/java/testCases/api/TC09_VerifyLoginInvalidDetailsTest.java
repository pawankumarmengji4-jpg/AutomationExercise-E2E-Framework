package testCases.api;

import static io.restassured.module.jsv.JsonSchemaValidator.matchesJsonSchemaInClasspath;
import static org.hamcrest.Matchers.equalTo;

import org.testng.annotations.Test;

import api.endpoints.UserEndpoints;
import api.payload.UserPayload;
import io.restassured.RestAssured;
import io.restassured.parsing.Parser;
import io.restassured.response.Response;
import utilities.JsonUtil;

public class TC09_VerifyLoginInvalidDetailsTest {

    @Test
    public void testVerifyLoginInvalidDetails() {

        RestAssured.registerParser("text/html", Parser.JSON);

        UserPayload invalidUser = JsonUtil.getInvalidLoginUser();
        Response response = UserEndpoints.verifyLogin(invalidUser.getEmail(), invalidUser.getPassword());

        System.out.println(response.asString());

        response.then()
            .statusCode(200)
            .body(matchesJsonSchemaInClasspath("schema/message.json"))
            .body("responseCode", equalTo(404))
            .body("message", equalTo("User not found!"));
    }
}
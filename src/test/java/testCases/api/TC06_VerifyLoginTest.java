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

public class TC06_VerifyLoginTest {

    @Test
    public void testVerifyLogin() {

        RestAssured.registerParser("text/html", Parser.JSON);

        UserPayload validUser = JsonUtil.getValidLoginUser();
        Response response = UserEndpoints.verifyLogin(validUser.getEmail(), validUser.getPassword());

        System.out.println(response.asString());

        response.then()
            .statusCode(200)
            .body(matchesJsonSchemaInClasspath("schema/message.json"))
            .body("responseCode", equalTo(200))
            .body("message", equalTo("User exists!"));
    }
}
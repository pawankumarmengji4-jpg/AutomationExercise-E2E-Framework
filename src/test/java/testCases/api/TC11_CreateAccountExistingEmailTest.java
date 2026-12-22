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

public class TC11_CreateAccountExistingEmailTest {

    @Test
    public void testCreateAccountWithExistingEmail() {

        RestAssured.registerParser("text/html", Parser.JSON);

        UserPayload payload = JsonUtil.getFirstUser();
        payload.setEmail(JsonUtil.getValidLoginUser().getEmail());

        Response response = UserEndpoints.createUser(payload);

        System.out.println(response.asString());

        response.then()
            .statusCode(200)
            .body(matchesJsonSchemaInClasspath("schema/message.json"))
            .body("responseCode", equalTo(400))
            .body("message", equalTo("Email already exists!"));
    }
}
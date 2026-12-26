package testCases.api;

import static io.restassured.module.jsv.JsonSchemaValidator.matchesJsonSchemaInClasspath;
import static org.hamcrest.Matchers.equalTo;

import org.testng.Assert;
import org.testng.annotations.Test;

import api.endpoints.UserEndpoints;
import api.payload.UserPayload;
import api.specification.SpecFactory;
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
            .spec(SpecFactory.responseSpec(200));

        Assert.assertTrue(response.asString().trim().startsWith("{"),
            "Expected JSON but got HTML. Site blocked the request. Status: " + response.statusCode());

        response.then()
            .body(matchesJsonSchemaInClasspath("schema/message.json"))
            .body("message", equalTo("User exists!"));
    }
}
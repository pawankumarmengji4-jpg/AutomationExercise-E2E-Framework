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
import utilities.FakerUtils;
import utilities.JsonUtil;

public class TC10_CreateAccountTest {

    @Test
    public void testCreateAccount() {

        RestAssured.registerParser("text/html", Parser.JSON);

        UserPayload payload = JsonUtil.getFirstUser();
        payload.setEmail(FakerUtils.getUniqueEmail());

        Response response = UserEndpoints.createUser(payload);

        System.out.println(response.asString());

        response.then()
            .spec(SpecFactory.responseSpec(201));

        Assert.assertTrue(response.asString().trim().startsWith("{"),
            "Expected JSON but got HTML. Site blocked the request. Status: " + response.statusCode());

        response.then()
            .body(matchesJsonSchemaInClasspath("schema/message.json"))
            .body("message", equalTo("User created!"));
    }
}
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

public class TC14_UpdateAccountTest {

    @Test
    public void testUpdateAccount() {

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

        UserPayload updateData = JsonUtil.getUpdateData();
        payload.setName(updateData.getName());
        payload.setCity(updateData.getCity());
        payload.setMobile_number(updateData.getMobile_number());

        Response response = UserEndpoints.updateUser(payload);
        System.out.println(response.asString());

        response.then()
            .statusCode(200)
            .body(matchesJsonSchemaInClasspath("schema/message.json"))
            .body("responseCode", equalTo(200))
            .body("message", equalTo("User updated!"));
    }
}
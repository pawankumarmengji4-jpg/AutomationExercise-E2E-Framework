package testCases.petstore.testcases;

import static io.restassured.module.jsv.JsonSchemaValidator.matchesJsonSchemaInClasspath;
import static org.hamcrest.Matchers.lessThan;

import org.testng.Assert;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.Test;

import com.github.javafaker.Faker;

import api.auth.TokenManager;
import api.specification.SpecFactory;
import io.restassured.response.Response;
import testCases.petstore.endpoints.userEndPoints;
import testCases.petstore.payload.user;

public class UserTest {

    Faker faker;
    user userPayload;

    @BeforeClass
    public void generateTestData() {
        faker = new Faker();
        userPayload = new user();

        userPayload.setId(faker.number().numberBetween(1000, 999999));
        userPayload.setUsername(faker.name().username());
        userPayload.setFirstName(faker.name().firstName());
        userPayload.setLastName(faker.name().lastName());
        userPayload.setEmail(faker.internet().safeEmailAddress());
        userPayload.setPassword(faker.internet().password(5, 10));
        userPayload.setPhone(faker.phoneNumber().cellPhone());
    }

    @Test(priority = 1)
    public void testCreateUser() {
        Response response = userEndPoints.createUser(userPayload);

        response.then()
            .spec(SpecFactory.petstoreResponseSpec())
            .log().all();
    }

    @Test(priority = 2)
    public void testLoginUser() {
        Response response = userEndPoints.loginUser(
                userPayload.getUsername(), userPayload.getPassword());

        response.then()
            .spec(SpecFactory.petstoreResponseSpec())
            .log().all();

        String message = response.jsonPath().getString("message");
        String token = message.split(":")[1].trim();

        TokenManager.setToken(token);
        System.out.println("Token received: " + token);

        Assert.assertFalse(token.isEmpty(), "Token is empty");
    }

    @Test(priority = 3)
    public void testGetUserData() {
        Response response = userEndPoints.GetUser(this.userPayload.getUsername());

        response.then()
            .spec(SpecFactory.petstoreResponseSpec())
            .time(lessThan(5000L))
            .body(matchesJsonSchemaInClasspath("schema/user-schema.json"))
            .log().all();

        user responseUser = response.as(user.class);

        Assert.assertEquals(responseUser.getUsername(), userPayload.getUsername(), "Username match nahi hua");
        Assert.assertEquals(responseUser.getEmail(), userPayload.getEmail(), "Email match nahi hua");
        Assert.assertEquals(responseUser.getFirstName(), userPayload.getFirstName(), "FirstName match nahi hua");
    }

    @Test(priority = 4)
    public void testUpdateUser() {
        userPayload.setFirstName(faker.name().firstName());
        Response response = userEndPoints.UpdateUser(this.userPayload.getUsername(), userPayload);

        response.then()
            .spec(SpecFactory.petstoreResponseSpec())
            .log().all();

        Response responsePostUpdate = userEndPoints.GetUser(this.userPayload.getUsername());

        responsePostUpdate.then()
            .spec(SpecFactory.petstoreResponseSpec())
            .log().all();

        user updatedUser = responsePostUpdate.as(user.class);
        Assert.assertEquals(updatedUser.getFirstName(), userPayload.getFirstName(), "Update ke baad FirstName match nahi hua");
    }

    @Test(priority = 5)
    public void testDeleteUser() {
        Response response = userEndPoints.DeleteUser(this.userPayload.getUsername());

        response.then()
            .spec(SpecFactory.petstoreResponseSpec())
            .log().all();

        Response responseAfterDelete = userEndPoints.GetUser(this.userPayload.getUsername());

        responseAfterDelete.then()
            .statusCode(404)
            .log().all();
    }
}
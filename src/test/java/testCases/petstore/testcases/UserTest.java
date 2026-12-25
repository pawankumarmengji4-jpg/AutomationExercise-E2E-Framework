package testCases.petstore.testcases;

import static io.restassured.module.jsv.JsonSchemaValidator.matchesJsonSchemaInClasspath;
import static org.hamcrest.Matchers.lessThan;

import org.testng.Assert;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.Test;

import net.datafaker.Faker;

import api.auth.TokenManager;
import api.specification.SpecFactory;
import io.restassured.response.Response;
import testCases.petstore.endpoints.UserEndpoints;
import testCases.petstore.payload.PetstoreUser;

public class UserTest {

    Faker faker;
    PetstoreUser userPayload;

    @BeforeClass
    public void generateTestData() {
        faker = new Faker();
        userPayload = new PetstoreUser();

        userPayload.setId(faker.number().numberBetween(1000, 999999));
        userPayload.setUsername(faker.credentials().username());
        userPayload.setFirstName(faker.name().firstName());
        userPayload.setLastName(faker.name().lastName());
        userPayload.setEmail(faker.internet().safeEmailAddress());
        userPayload.setPassword(faker.credentials().password());
        userPayload.setPhone(faker.phoneNumber().cellPhone());
    }

    @Test(priority = 1)
    public void testCreateUser() {
        Response response = UserEndpoints.createUser(userPayload);

        response.then()
            .spec(SpecFactory.petstoreResponseSpec())
            .log().all();
    }

    @Test(priority = 2)
    public void testLoginUser() {
        Response response = UserEndpoints.loginUser(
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
        Response response = UserEndpoints.GetUser(this.userPayload.getUsername());

        response.then()
            .spec(SpecFactory.petstoreResponseSpec())
            .time(lessThan(5000L))
            .body(matchesJsonSchemaInClasspath("schema/PetstoreUser-schema.json"))
            .log().all();

        PetstoreUser responseUser = response.as(PetstoreUser.class);

        Assert.assertEquals(responseUser.getUsername(), userPayload.getUsername(), "Username mismatch");
        Assert.assertEquals(responseUser.getEmail(), userPayload.getEmail(), "Email mismatch");
        Assert.assertEquals(responseUser.getFirstName(), userPayload.getFirstName(), "First name mismatch");
    }

    @Test(priority = 4)
    public void testUpdateUser() {
        userPayload.setFirstName(faker.name().firstName());
        Response response = UserEndpoints.UpdateUser(this.userPayload.getUsername(), userPayload);

        response.then()
            .spec(SpecFactory.petstoreResponseSpec())
            .log().all();

        Response responsePostUpdate = UserEndpoints.GetUser(this.userPayload.getUsername());

        responsePostUpdate.then()
            .spec(SpecFactory.petstoreResponseSpec())
            .log().all();

        PetstoreUser updatedUser = responsePostUpdate.as(PetstoreUser.class);
        Assert.assertEquals(updatedUser.getFirstName(), userPayload.getFirstName(), "Update ke baad First name mismatch");
    }

    @Test(priority = 5)
    public void testDeleteUser() {
        Response response = UserEndpoints.DeleteUser(this.userPayload.getUsername());

        response.then()
            .spec(SpecFactory.petstoreResponseSpec())
            .log().all();

        Response responseAfterDelete = UserEndpoints.GetUser(this.userPayload.getUsername());

        responseAfterDelete.then()
            .statusCode(404)
            .log().all();
    }
}
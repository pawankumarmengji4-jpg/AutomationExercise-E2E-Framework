package testCases.petstore.testcases;

import org.testng.Assert;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.Test;

import com.github.javafaker.Faker;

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

        userPayload.setId(faker.idNumber().hashCode());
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

        response.then().log().all();

        Assert.assertEquals(response.getStatusCode(), 200);
    }

    @Test(priority = 2)
    public void testGetUserData() {
        Response response = userEndPoints.GetUser(this.userPayload.getUsername());

        System.out.println("Read User Data.");
        response.then().log().all();

        Assert.assertEquals(response.getStatusCode(), 200);
    }

    @Test(priority = 3)
    public void testUpdateUser() {
        userPayload.setFirstName(faker.name().firstName());
        Response response = userEndPoints.UpdateUser(this.userPayload.getUsername(), userPayload);

        response.then().log().all();

        Assert.assertEquals(response.getStatusCode(), 200);

        Response responsePostUpdate = userEndPoints.GetUser(this.userPayload.getUsername());

        System.out.println("After Update User Data.");
        responsePostUpdate.then().log().all();
    }

    @Test(priority = 4)
    public void testDeleteUser() {
        Response response = userEndPoints.DeleteUser(this.userPayload.getUsername());

        System.out.println("Delete User Data.");
        response.then().log().all();

        Assert.assertEquals(response.getStatusCode(), 200);
    }
}
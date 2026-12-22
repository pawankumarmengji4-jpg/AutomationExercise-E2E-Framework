package testCases.petstore.testcases;

import org.testng.Assert;
import org.testng.annotations.Test;

import com.fasterxml.jackson.core.JsonProcessingException;

import api.specification.SpecFactory;
import io.restassured.response.Response;
import testCases.petstore.endpoints.userEndPoints;
import testCases.petstore.payload.user;
import testCases.petstore.utilities.DataProviders;

public class UserTestDD {

    @Test(priority = 1, dataProvider = "AllData", dataProviderClass = DataProviders.class)
    public void testCreateUser(String userId, String UserName, String fname, String lname, String email, String pwd, String phone) throws JsonProcessingException {

        user userPayload = new user();

        userPayload.setId(Integer.parseInt(userId));
        userPayload.setUsername(UserName);
        userPayload.setFirstName(fname);
        userPayload.setLastName(lname);
        userPayload.setEmail(email);
        userPayload.setPassword(pwd);
        userPayload.setPhone(phone);

        // Serialization - Java POJO to JSON (handled internally by RestAssured)
        Response response = userEndPoints.createUser(userPayload);

        response.then()
            .spec(SpecFactory.petstoreResponseSpec())
            .log().all();
    }

    @Test(priority = 3, dataProvider = "UserNamesData", dataProviderClass = DataProviders.class)
    public void testDeleteUser(String username) {

        Response response = userEndPoints.DeleteUser(username);

        System.out.println("Delete User Data.");

        response.then()
            .spec(SpecFactory.petstoreResponseSpec())
            .log().all();
    }

    @Test(priority = 2, dataProvider = "AllData", dataProviderClass = DataProviders.class)
    public void testGetUserData(String userId, String UserName, String fname, String lname, String email, String pwd, String phone) {

        Response response = userEndPoints.GetUser(UserName);

        response.then()
            .spec(SpecFactory.petstoreResponseSpec())
            .log().all();

        // Deserialization - JSON to Java POJO
        user userObj = response.as(user.class);
        Assert.assertEquals(userObj.getUsername(), UserName);
        Assert.assertEquals(userObj.getFirstName(), fname);
        Assert.assertEquals(userObj.getLastName(), lname);
        Assert.assertEquals(userObj.getEmail(), email);
        Assert.assertEquals(userObj.getPhone(), phone);
    }
}
package testCases.petstore.testcases;

import org.testng.Assert;
import org.testng.annotations.Test;

import com.fasterxml.jackson.core.JsonProcessingException;

import api.specification.SpecFactory;
import io.restassured.response.Response;
import testCases.petstore.endpoints.UserEndpoints;
import testCases.petstore.payload.PetstoreUser;
import testCases.petstore.utilities.DataProviders;

public class UserTestDD {

    @Test(priority = 1, dataProvider = "AllData", dataProviderClass = DataProviders.class)
    public void testCreateUser(String userId, String UserName, String fname, String lname, String email, String pwd, String phone) throws JsonProcessingException {

        PetstoreUser userPayload = new PetstoreUser();

        userPayload.setId(Integer.parseInt(userId));
        userPayload.setUsername(UserName);
        userPayload.setFirstName(fname);
        userPayload.setLastName(lname);
        userPayload.setEmail(email);
        userPayload.setPassword(pwd);
        userPayload.setPhone(phone);

        // Serialization - Java POJO to JSON (handled internally by RestAssured)
        Response response = UserEndpoints.createUser(userPayload);

        response.then()
            .spec(SpecFactory.petstoreResponseSpec())
            .log().all();
    }

    @Test(priority = 3, dataProvider = "UserNamesData", dataProviderClass = DataProviders.class)
    public void testDeleteUser(String username) {

        Response response = UserEndpoints.DeleteUser(username);

        System.out.println("Delete User Data.");

        response.then()
            .spec(SpecFactory.petstoreResponseSpec())
            .log().all();
    }

    @Test(priority = 2, dataProvider = "AllData", dataProviderClass = DataProviders.class)
    public void testGetUserData(String userId, String UserName, String fname, String lname, String email, String pwd, String phone) {

        Response response = UserEndpoints.GetUser(UserName);

        response.then()
            .spec(SpecFactory.petstoreResponseSpec())
            .log().all();

        // Deserialization - JSON to Java POJO
        PetstoreUser userObj = response.as(PetstoreUser.class);
        Assert.assertEquals(userObj.getUsername(), UserName);
        Assert.assertEquals(userObj.getFirstName(), fname);
        Assert.assertEquals(userObj.getLastName(), lname);
        Assert.assertEquals(userObj.getEmail(), email);
        Assert.assertEquals(userObj.getPhone(), phone);
    }
}
package testCases.e2e;

import org.testng.Assert;
import org.testng.annotations.Test;

import api.endpoints.UserEndpoints;
import api.payload.UserPayload;
import io.restassured.response.Response;
import pageObjects.LoginPage;
import testCases.api.BaseTest;
import utilities.JsonUtil;
import utilities.ReadConfig;

public class TC02_InvalidLogin extends BaseTest {

    @Test(groups = {"smoke", "regression"}, enabled = true)
    public void testInvalidLogin() {

        // Step 1 - Get invalid user data from JSON
        UserPayload user = JsonUtil.getInvalidLoginUser();

        // Step 2 - API: Verify invalid login should not return User exists
        Response loginRes = UserEndpoints.verifyLogin(user.getEmail(), user.getPassword());
        Assert.assertFalse(loginRes.asString().contains("User exists"),
                "User exists returned for invalid user: " + loginRes.asString());

        // Step 3 - UI: Verify invalid login should not allow user to login
        LoginPage loginPage = new LoginPage(getDriver());
        getDriver().get(ReadConfig.getProperty("loginUrl"));
        loginPage.login(user.getEmail(), user.getPassword());
        Assert.assertFalse(loginPage.isLoggedIn(), "User logged in with invalid credentials!");
    }
}
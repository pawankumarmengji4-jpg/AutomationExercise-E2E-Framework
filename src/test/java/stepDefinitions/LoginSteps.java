package stepDefinitions;

import org.testng.Assert;

import api.endpoints.UserEndpoints;
import api.payload.UserPayload;
import base.BaseTest;
import io.cucumber.java.en.And;
import io.cucumber.java.en.Given;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;
import io.restassured.response.Response;
import pageObjects.LoginPage;
import utilities.JsonUtil;
import utilities.ReadConfig;

public class LoginSteps extends BaseTest {

    private LoginPage loginPage;
    private UserPayload user;

    @Given("the user is on the login page")
    public void userIsOnLoginPage() {
        loginPage = new LoginPage(getDriver());
        getDriver().get(ReadConfig.getProperty("loginUrl"));
    }

    @When("the user logs in with invalid credentials from test data")
    public void loginWithInvalidCredentials() {
        user = JsonUtil.getInvalidLoginUser();
        loginPage.login(user.getEmail(), user.getPassword());
    }

    @Then("the user should not be logged in")
    public void userShouldNotBeLoggedIn() {
        Assert.assertFalse(loginPage.isLoggedIn(),
                "User logged in with invalid credentials!");
    }

    @And("an error message should be displayed")
    public void errorMessageShouldBeDisplayed() {
        Assert.assertTrue(loginPage.isErrorDisplayed(),
                "Error message not displayed for invalid login");
    }

    @And("the API should not return user exists for the same credentials")
    public void apiShouldNotReturnUserExists() {
        Response loginRes = UserEndpoints.verifyLogin(user.getEmail(), user.getPassword());
        Assert.assertFalse(loginRes.asString().contains("User exists"),
                "User exists returned for invalid user: " + loginRes.asString());
    }
}
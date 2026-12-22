package testCases.e2e;

import org.testng.Assert;
import org.testng.annotations.Test;

import api.endpoints.UserEndpoints;
import api.payload.UserPayload;
import io.restassured.response.Response;
import pageObjects.LoginPage;
import pageObjects.ProductsPage;
import utilities.ReadConfig;
import testCases.api.BaseTest;
import utilities.JsonUtil;

public class TC01_E2E_UserJourney extends BaseTest {


    @Test(groups = {"smoke", "regression"}, enabled = true)
    public void testE2EFlow() {
    	

        logger.info("TC01 E2E User Journey started");
        // Step 1 - Get test data from JSON, create unique email for every run
    	UserPayload user = JsonUtil.getFirstUser();
        user.setEmail("testuser" + System.currentTimeMillis() + "@gmail.com");

        logger.info("Created unique email: " + user.getEmail());
        // Step 2 - API: Create user
        Response createRes = UserEndpoints.createUser(user);
        Assert.assertTrue(createRes.asString().contains("User created"),
                "User creation failed: " + createRes.asString());
        
        
        logger.info("API: Verifying login");
        // Step 3 - API: Verify login
        Response loginRes = UserEndpoints.verifyLogin(user.getEmail(), user.getPassword());
        Assert.assertTrue(loginRes.asString().contains("User exists"),
                "API Login verification failed: " + loginRes.asString());

        logger.info("API: Login verified");
        // Step 4 - UI: Login with same user
        LoginPage loginPage = new LoginPage(getDriver());
        getDriver().get(ReadConfig.getProperty("loginUrl"));
        loginPage.login(user.getEmail(), user.getPassword());
        Assert.assertTrue(loginPage.isLoggedIn(), "UI Login Failed");

        logger.info("UI: Login successful");
        // Step 5 - UI: Search product
        ProductsPage productsPage = new ProductsPage(getDriver());
        getDriver().get(ReadConfig.getProperty("productsUrl"));
        Assert.assertTrue(productsPage.isAllProductsDisplayed(), "All Products page did not open");
        productsPage.searchProduct(JsonUtil.getSearchProduct());
        Assert.assertTrue(productsPage.isSearchedProductsDisplayed(), "Searched Products not displayed");

        logger.info("UI: Searched product displayed");
        // Step 6 - API: Cleanup - Delete user
        Response deleteRes = UserEndpoints.deleteUser(user.getEmail(), user.getPassword());
        Assert.assertTrue(deleteRes.asString().contains("Account deleted"),
                "User deletion failed: " + deleteRes.asString());
    }
}
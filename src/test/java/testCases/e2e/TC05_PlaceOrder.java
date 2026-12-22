package testCases.e2e;

import org.testng.Assert;
import org.testng.annotations.Test;
import api.endpoints.Routes;
import api.endpoints.UserEndpoints;
import api.payload.UserPayload;
import io.restassured.response.Response;
import pageObjects.CartPage;
import pageObjects.CheckoutPage;
import pageObjects.LoginPage;
import pageObjects.ProductsPage;
import testCases.api.BaseTest;
import utilities.JsonUtil;
import utilities.ReadConfig;

public class TC05_PlaceOrder extends BaseTest {

    @Test(groups = {"regression"}, enabled = true)
    public void testPlaceOrder() {
        // Step 0 - Create a fresh unique user via API (same pattern as TC01)
        UserPayload user = JsonUtil.getFirstUser();
        user.setEmail("testuser" + System.currentTimeMillis() + "@gmail.com");

        Response createRes = UserEndpoints.createUser(user);
        Assert.assertTrue(createRes.asString().contains("User created"),
                "User creation failed: " + createRes.asString());

        // Step 1 - Login with same user
        LoginPage loginPage = new LoginPage(getDriver());
        getDriver().get(ReadConfig.getProperty("loginUrl"));
        loginPage.login(user.getEmail(), user.getPassword());
        Assert.assertTrue(loginPage.isLoggedIn(), "UI Login Failed");

        // Step 2 - Add to Cart
        getDriver().get(Routes.ui_products_url);
        ProductsPage productsPage = new ProductsPage(getDriver());
        productsPage.searchProduct(JsonUtil.getSearchProduct());
        productsPage.addFirstProductToCart();
        productsPage.clickViewCart();

        // Step 3 - Checkout + Payment
        CartPage cartPage = new CartPage(getDriver());
        cartPage.clickProceedToCheckout();

        CheckoutPage checkoutPage = new CheckoutPage(getDriver());
        checkoutPage.clickPlaceOrder();
        checkoutPage.enterPaymentDetails();

        // Step 4 - Verify
        Assert.assertTrue(checkoutPage.isOrderConfirmed(), "Order not confirmed!");

        // Step 5 - Cleanup - Delete user
        Response deleteRes = UserEndpoints.deleteUser(user.getEmail(), user.getPassword());
        Assert.assertTrue(deleteRes.asString().contains("Account deleted"),
                "User deletion failed: " + deleteRes.asString());
    }
}
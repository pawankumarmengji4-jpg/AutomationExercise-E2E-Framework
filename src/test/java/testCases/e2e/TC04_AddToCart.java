package testCases.e2e;

import org.testng.Assert;
import org.testng.annotations.Test;
import api.endpoints.Routes;
import pageObjects.CartPage;
import pageObjects.ProductsPage;
import testCases.api.BaseTest;
import utilities.JsonUtil;

public class TC04_AddToCart extends BaseTest {

    @Test(groups = {"sanity", "regression", "partialRegression"}, enabled = true)
    public void testAddToCart() {
        String product = JsonUtil.getSearchProduct();

        // Step 1 - Go to Products page
        getDriver().get(Routes.ui_products_url);
        ProductsPage productsPage = new ProductsPage(getDriver());

        // Step 2 - Search + Add to Cart
        productsPage.searchProduct(product);
        productsPage.addFirstProductToCart();
        productsPage.clickViewCart();

        // Step 3 - Verify in Cart
        CartPage cartPage = new CartPage(getDriver());
        Assert.assertTrue(cartPage.getCartCount() > 0, "Cart is empty!");
    }
}
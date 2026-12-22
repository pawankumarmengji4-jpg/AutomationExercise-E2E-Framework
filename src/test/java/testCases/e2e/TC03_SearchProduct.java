package testCases.e2e;

import org.testng.Assert;
import org.testng.annotations.Test;

import api.endpoints.ProductEndpoints;
import api.endpoints.Routes;
import io.restassured.response.Response;
import testCases.api.BaseTest;
import pageObjects.ProductsPage;
import utilities.JsonUtil;

public class TC03_SearchProduct extends BaseTest {

    @Test(groups = {"sanity", "regression", "partialRegression"}, enabled = true)
    public void testSearchProduct() {

        // Step 1 - Get search product from JSON
        String product = JsonUtil.getSearchProduct();

     // Step 2 - API: Verify search product API returns results
        Response searchRes = ProductEndpoints.searchProduct(product);
        Assert.assertEquals(searchRes.getStatusCode(), 200, "Search Product API failed");
        
     // Step 3 - UI: Search product in UI and verify results
        getDriver().get(Routes.ui_products_url);
        ProductsPage productsPage = new ProductsPage(getDriver());
        productsPage.searchProduct(product);
        Assert.assertTrue(productsPage.isSearchedProductsDisplayed());
    }
}
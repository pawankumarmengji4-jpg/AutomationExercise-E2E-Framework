package stepDefinitions;

import org.testng.Assert;

import api.endpoints.ProductEndpoints;
import api.endpoints.Routes;
import base.BaseTest;
import io.cucumber.java.en.And;
import io.cucumber.java.en.Given;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;
import io.restassured.response.Response;
import pageObjects.ProductsPage;

public class ProductSteps extends BaseTest {

    private ProductsPage productsPage;

    @Given("the user is on the products page")
    public void userIsOnProductsPage() {
        getDriver().get(Routes.ui_products_url);
        productsPage = new ProductsPage(getDriver());
        Assert.assertTrue(productsPage.isAllProductsDisplayed(),
                "All Products page not displayed");
    }

    @When("the user searches for {string}")
    public void userSearchesFor(String product) {
        productsPage.searchProduct(product);
    }

    @Then("searched products should be displayed")
    public void searchedProductsShouldBeDisplayed() {
        Assert.assertTrue(productsPage.isSearchedProductsDisplayed(),
                "Searched Products heading not displayed");
    }

    @And("at least one product should be listed")
    public void atLeastOneProductShouldBeListed() {
        Assert.assertTrue(productsPage.getProductsCount() > 0,
                "No products listed after search");
    }

    @And("the search API should return success for {string}")
    public void searchApiShouldReturnSuccess(String product) {
        Response searchRes = ProductEndpoints.searchProduct(product);
        Assert.assertEquals(searchRes.getStatusCode(), 200,
                "Search Product API failed for: " + product);
    }
}
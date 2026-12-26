package testCases.api;

import org.testng.Assert;
import org.testng.annotations.Test;

import api.endpoints.ProductEndpoints;
import api.specification.SpecFactory;
import io.restassured.RestAssured;
import io.restassured.parsing.Parser;
import io.restassured.response.Response;

public class TC02_API_GetAllBrands {

    @Test
    public void testGetAllBrands() {

        RestAssured.registerParser("text/html", Parser.JSON);

        Response response = ProductEndpoints.getAllBrands();

        response.then()
            .spec(SpecFactory.responseSpec(200));

        Assert.assertTrue(response.asString().trim().startsWith("{"),
            "Expected JSON but got HTML. Site blocked the request. Status: " + response.statusCode());

        System.out.println(response.jsonPath().prettify());

        int totalBrands = response.jsonPath().getList("brands").size();
        Assert.assertTrue(totalBrands > 0, "Brands list empty hai");

        String firstBrand = response.jsonPath().getString("brands[0].brand");
        Assert.assertNotNull(firstBrand);

        System.out.println("Total Brands: " + totalBrands);
        System.out.println("First Brand: " + firstBrand);
    }
}
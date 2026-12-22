package testCases.api;

import org.testng.Assert;
import org.testng.annotations.Test;

import api.endpoints.ProductEndpoints;
import io.restassured.response.Response;

public class TC02_API_GetAllBrands {

    @Test
    public void testGetAllBrands() {

        Response response = ProductEndpoints.getAllBrands();

        System.out.println(response.jsonPath().prettify());

        Assert.assertEquals(response.getStatusCode(), 200);

        int responseCode = response.jsonPath().getInt("responseCode");
        Assert.assertEquals(responseCode, 200);

        int totalBrands = response.jsonPath().getList("brands").size();
        Assert.assertTrue(totalBrands > 0, "Brands list empty hai");

        String firstBrand = response.jsonPath().getString("brands[0].brand");
        Assert.assertNotNull(firstBrand);

        System.out.println("Total Brands: " + totalBrands);
        System.out.println("First Brand: " + firstBrand);
    }
}
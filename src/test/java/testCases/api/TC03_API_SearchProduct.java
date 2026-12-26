package testCases.api;

import static io.restassured.module.jsv.JsonSchemaValidator.matchesJsonSchemaInClasspath;
import static org.hamcrest.Matchers.containsStringIgnoringCase;
import static org.hamcrest.Matchers.greaterThan;
import static org.hamcrest.Matchers.containsString;

import org.testng.Assert;
import org.testng.annotations.Test;

import api.endpoints.ProductEndpoints;
import api.specification.SpecFactory;
import io.restassured.RestAssured;
import io.restassured.parsing.Parser;
import io.restassured.response.Response;
import utilities.JsonUtil;

public class TC03_API_SearchProduct {

    @Test
    public void testSearchProduct() {

        RestAssured.registerParser("text/html", Parser.JSON);

        String searchTerm = JsonUtil.getSearchProduct();
        Response response = ProductEndpoints.searchProduct(searchTerm);

        response.then()
            .spec(SpecFactory.responseSpec(200));

        Assert.assertTrue(response.asString().trim().startsWith("{"),
            "Expected JSON but got HTML. Site blocked the request. Status: " + response.statusCode());

        System.out.println(response.jsonPath().prettify());

        response.then()
            .log().ifValidationFails()
            .header("Content-Type", containsString("text/html"))
            .body(matchesJsonSchemaInClasspath("schema/products.json"))
            .body("products.size()", greaterThan(0))
            .body("products[0].name", containsStringIgnoringCase(searchTerm));
    }
}
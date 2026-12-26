package testCases.api;

import static io.restassured.module.jsv.JsonSchemaValidator.matchesJsonSchemaInClasspath;
import static org.hamcrest.Matchers.greaterThan;
import static org.hamcrest.Matchers.notNullValue;

import org.testng.Assert;
import org.testng.annotations.Test;

import api.endpoints.ProductEndpoints;
import api.specification.SpecFactory;
import io.restassured.RestAssured;
import io.restassured.parsing.Parser;
import io.restassured.response.Response;

public class TC01_API_GetAllProducts {

    @Test
    public void testGetAllProducts() {

        RestAssured.registerParser("text/html", Parser.JSON);

        Response response = ProductEndpoints.getAllProducts();

        response.then()
            .spec(SpecFactory.responseSpec(200));

        Assert.assertTrue(response.asString().trim().startsWith("{"),
            "Expected JSON but got HTML. Site blocked the request. Status: " + response.statusCode());

        System.out.println(response.jsonPath().prettify());

        response.then()
            .body(matchesJsonSchemaInClasspath("schema/products.json"))
            .body("products.size()", greaterThan(0))
            .body("products[0].name", notNullValue());
    }
}
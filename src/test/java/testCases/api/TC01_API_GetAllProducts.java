package testCases.api;

import static io.restassured.module.jsv.JsonSchemaValidator.matchesJsonSchemaInClasspath;
import static org.hamcrest.Matchers.equalTo;
import static org.hamcrest.Matchers.greaterThan;
import static org.hamcrest.Matchers.notNullValue;

import org.testng.annotations.Test;

import api.endpoints.ProductEndpoints;
import io.restassured.RestAssured;
import io.restassured.parsing.Parser;
import io.restassured.response.Response;

public class TC01_API_GetAllProducts {

    @Test
    public void testGetAllProducts() {

        RestAssured.registerParser("text/html", Parser.JSON);

        Response response = ProductEndpoints.getAllProducts();

        System.out.println(response.jsonPath().prettify());

        response.then()
            .statusCode(200)
            .body(matchesJsonSchemaInClasspath("schema/products.json"))
            .body("responseCode", equalTo(200))
            .body("products.size()", greaterThan(0))
            .body("products[0].name", notNullValue());
    }
}
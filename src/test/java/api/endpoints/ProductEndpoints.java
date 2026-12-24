package api.endpoints;

import static io.restassured.RestAssured.given;

import api.specification.SpecFactory;
import io.restassured.response.Response;

public class ProductEndpoints {

    // Get All Products
    public static Response getAllProducts() {
        Response response = given()
                .spec(SpecFactory.baseSpec())
                .when()
                .get("/productsList");
        return response;
    }

    // Get All Brands
    public static Response getAllBrands() {
        Response response = given()
                .spec(SpecFactory.baseSpec())
                .when()
                .get("/brandsList");
        return response;
    }

    // Search Product
    public static Response searchProduct(String product) {
        return given()
                .spec(SpecFactory.formSpec())
                .formParam("search_product", product)
                .when()
                .post("/searchProduct");
    }

    // Update All Products (PUT - Not Supported)
    public static Response putAllProducts() {
        Response response = given()
                .spec(SpecFactory.baseSpec())
                .when()
                .put("/productsList");
        return response;
    }

    // Search Product Without Parameter
    public static Response searchProductWithoutParam() {
        Response response = given()
                .spec(SpecFactory.formSpec())
                .when()
                .post("/searchProduct");
        return response;
    }
    
}
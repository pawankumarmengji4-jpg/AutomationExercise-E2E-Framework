package api.endpoints;

import static io.restassured.RestAssured.given;

import api.specification.SpecFactory;
import io.restassured.response.Response;

public class ProductEndpoints {

    private static Response checkJson(Response response) {
        String body = response.asString().trim();
        if (!body.startsWith("{")) {
            String preview = body.length() > 200 ? body.substring(0, 200) : body;
            throw new AssertionError(
                "Expected JSON but got HTML. Site blocked the request. Status: "
                + response.statusCode() + "\nBody starts with: " + preview);
        }
        return response;
    }

    // Get All Products
    public static Response getAllProducts() {
        Response response = given()
                .spec(SpecFactory.baseSpec())
                .when()
                .get("/productsList");
        return checkJson(response);
    }

    // Get All Brands
    public static Response getAllBrands() {
        Response response = given()
                .spec(SpecFactory.baseSpec())
                .when()
                .get("/brandsList");
        return checkJson(response);
    }

    // Search Product
    public static Response searchProduct(String product) {
        Response response = given()
                .spec(SpecFactory.formSpec())
                .formParam("search_product", product)
                .when()
                .post("/searchProduct");
        return checkJson(response);
    }

    // Update All Products (PUT - Not Supported)
    public static Response putAllProducts() {
        Response response = given()
                .spec(SpecFactory.baseSpec())
                .when()
                .put("/productsList");
        return checkJson(response);
    }

    // Search Product Without Parameter
    public static Response searchProductWithoutParam() {
        Response response = given()
                .spec(SpecFactory.formSpec())
                .when()
                .post("/searchProduct");
        return checkJson(response);
    }
    
}
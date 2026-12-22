package api.endpoints;

import static io.restassured.RestAssured.given;
import io.restassured.response.Response;

public class ProductEndpoints {
    
    // Get All Products
    public static Response getAllProducts() {
        Response response = given()
                .when()
                .get(Routes.productsList_url);
        return response;
    }

    // Get All Brands
    public static Response getAllBrands() {
        Response response = given()
                .when()
                .get(Routes.brandsList_url);
        return response;
    }
    
    public static Response searchProduct(String product) {
        return given()
                .contentType("application/x-www-form-urlencoded")
                .formParam("search_product", product)
                .when()
                .post(Routes.searchProduct_url);
    }
 // Update All Products (PUT - Not Supported)
    public static Response putAllProducts() {
        Response response = given()
                .when()
                .put(Routes.productsList_url);
        return response;
    }
 // Search Product Without Parameter
    public static Response searchProductWithoutParam() {
        Response response = given()
                .contentType("application/x-www-form-urlencoded")
                .when()
                .post(Routes.searchProduct_url);
        return response;
    }
}
package api.endpoints;

import static io.restassured.RestAssured.given;
import io.restassured.response.Response;

public class ProductEndpoints {

    public static Response searchProduct(String product) {
        return given()
                .contentType("application/x-www-form-urlencoded")
                .formParam("search_product", product)
                .when()
                .post(Routes.searchProduct_url);
    }
}
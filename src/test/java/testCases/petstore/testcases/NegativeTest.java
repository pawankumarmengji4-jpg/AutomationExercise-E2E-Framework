package testCases.petstore.testcases;

import static io.restassured.RestAssured.given;

import java.util.UUID;

import org.testng.annotations.Test;

import api.specification.SpecFactory;
import io.restassured.response.Response;

public class NegativeTest {

    @Test(priority = 1)
    public void testGetPetWithNonNumericId() {
        Response response = given()
                .spec(SpecFactory.petstoreBaseSpec())
                .when()
                .get("/pet/abc");

        response.then()
            .statusCode(404)
            .log().all();
    }

    @Test(priority = 2)
    public void testDeleteNonExistentPet() {
        Response response = given()
                .spec(SpecFactory.petstoreBaseSpec())
                .when()
                .delete("/pet/-1");

        response.then()
            .statusCode(404)
            .log().all();
    }

    @Test(priority = 3)
    public void testGetNonExistentUser() {
        String username = "no_such_user_" + UUID.randomUUID();

        Response response = given()
                .spec(SpecFactory.petstoreBaseSpec())
                .pathParam("username", username)
                .when()
                .get("/user/{username}");

        response.then()
            .statusCode(404)
            .log().all();
    }

    @Test(priority = 4)
    public void testGetNonExistentOrder() {
        Response response = given()
                .spec(SpecFactory.petstoreBaseSpec())
                .when()
                .get("/store/order/-1");

        response.then()
            .statusCode(404)
            .log().all();
    }
}
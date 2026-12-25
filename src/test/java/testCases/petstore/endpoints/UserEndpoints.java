package testCases.petstore.endpoints;

import static io.restassured.RestAssured.given;

import api.specification.SpecFactory;
import io.restassured.response.Response;
import testCases.petstore.payload.PetstoreUser;

public class UserEndpoints {

    public static Response createUser(PetstoreUser payload) {
        
        Response response = given()
                .spec(SpecFactory.jsonSpec())
                .log().all()
                .body(payload)
                .when()
                .post("/user");
        return response;
    }

    public static Response GetUser(String userName) {
        Response response = given()
                .spec(SpecFactory.petstoreBaseSpec())
                .pathParam("username", userName)
                .when()
                .get("/user/{username}");
        
        return response;
    }

    public static Response UpdateUser(String userName, PetstoreUser payload) {
        Response response = given()
                .spec(SpecFactory.jsonSpec())
                .pathParam("username", userName)
                .body(payload)
                .when()
                .put("/user/{username}");
        return response;
    }

    public static Response DeleteUser(String userName) {
        Response response = given()
                .spec(SpecFactory.petstoreBaseSpec())
                .pathParam("username", userName)
                .when()
                .delete("/user/{username}");
        return response;
    }
    public static Response loginUser(String userName, String password) {
        Response response = given()
                .spec(SpecFactory.petstoreBaseSpec())
                .queryParam("username", userName)
                .queryParam("password", password)
                .when()
                .get("/user/login");
        return response;
    }
}
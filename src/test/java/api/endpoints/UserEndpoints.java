package api.endpoints;

import static io.restassured.RestAssured.given;

import api.payload.UserPayload;
import io.restassured.http.ContentType;
import io.restassured.response.Response;

public class UserEndpoints {

    // Create Account
    public static Response createUser(UserPayload payload) {
        Response response = given()
                .contentType(ContentType.URLENC)
                .formParam("name", payload.getName())
                .formParam("email", payload.getEmail())
                .formParam("password", payload.getPassword())
                .formParam("title", payload.getTitle())
                .formParam("birth_date", payload.getBirth_date())
                .formParam("birth_month", payload.getBirth_month())
                .formParam("birth_year", payload.getBirth_year())
                .formParam("firstname", payload.getFirstname())
                .formParam("lastname", payload.getLastname())
                .formParam("company", payload.getCompany())
                .formParam("address1", payload.getAddress1())
                .formParam("address2", payload.getAddress2())
                .formParam("country", payload.getCountry())
                .formParam("zipcode", payload.getZipcode())
                .formParam("state", payload.getState())
                .formParam("city", payload.getCity())
                .formParam("mobile_number", payload.getMobile_number())
                .when()
                .post(Routes.createAccount_url);
        return response;
    }

    // Verify Login
    public static Response verifyLogin(String email, String password) {
        Response response = given()
                .contentType(ContentType.URLENC)
                .formParam("email", email)
                .formParam("password", password)
                .when()
                .post(Routes.verifyLogin_url);
        return response;
    }

    // Verify Login Without Email
    public static Response verifyLoginWithoutEmail(String password) {
        Response response = given()
                .contentType(ContentType.URLENC)
                .formParam("password", password)
                .when()
                .post(Routes.verifyLogin_url);
        return response;
    }

    // Delete Verify Login
    public static Response deleteVerifyLogin() {
        Response response = given()
                .when()
                .delete(Routes.verifyLogin_url);
        return response;
    }

    // Get User Detail
    public static Response getUserDetail(String email) {
        Response response = given()
                .queryParam("email", email)
                .when()
                .get(Routes.getUserDetail_url);
        return response;
    }

    // Delete Account
    public static Response deleteUser(String email, String password) {
        Response response = given()
                .contentType(ContentType.URLENC)
                .formParam("email", email)
                .formParam("password", password)
                .when()
                .delete(Routes.deleteAccount_url);
        return response;
    }
    // Update Account
    public static Response updateUser(UserPayload payload) {
        Response response = given()
                .contentType(ContentType.URLENC)
                .formParam("name", payload.getName())
                .formParam("email", payload.getEmail())
                .formParam("password", payload.getPassword())
                .formParam("title", payload.getTitle())
                .formParam("birth_date", payload.getBirth_date())
                .formParam("birth_month", payload.getBirth_month())
                .formParam("birth_year", payload.getBirth_year())
                .formParam("firstname", payload.getFirstname())
                .formParam("lastname", payload.getLastname())
                .formParam("company", payload.getCompany())
                .formParam("address1", payload.getAddress1())
                .formParam("address2", payload.getAddress2())
                .formParam("country", payload.getCountry())
                .formParam("zipcode", payload.getZipcode())
                .formParam("state", payload.getState())
                .formParam("city", payload.getCity())
                .formParam("mobile_number", payload.getMobile_number())
                .when()
                .put(Routes.updateAccount_url);
        return response;
    }
    
}
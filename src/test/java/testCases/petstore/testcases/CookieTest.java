package testCases.petstore.testcases;

import static io.restassured.RestAssured.given;
import static org.hamcrest.Matchers.equalTo;

import org.testng.Assert;
import org.testng.annotations.Test;

import io.restassured.response.Response;

public class CookieTest {

    @Test
    public void testSendAndReceiveCookie() {
        Response setResponse = given()
                .baseUri("https://httpbin.org")
                .redirects().follow(false)
                .queryParam("session", "abc123")
                .when()
                .get("/cookies/set");

        setResponse.then().log().all();

        String cookieValue = setResponse.getCookie("session");
        System.out.println("Cookie mili: " + cookieValue);
        Assert.assertEquals(cookieValue, "abc123");

        Response sendResponse = given()
                .baseUri("https://httpbin.org")
                .cookie("session", cookieValue)
                .when()
                .get("/cookies");

        sendResponse.then()
            .statusCode(200)
            .body("cookies.session", equalTo("abc123"))
            .log().all();
    }
}
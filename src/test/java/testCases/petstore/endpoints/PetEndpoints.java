package testCases.petstore.endpoints;

import static io.restassured.RestAssured.given;

import java.io.File;

import api.specification.SpecFactory;
import io.restassured.response.Response;
import testCases.petstore.payload.PetstorePet;

public class PetEndpoints {

    public static Response createPet(PetstorePet payload) {
        Response response = given()
                .spec(SpecFactory.jsonSpec())
                .log().all()
                .body(payload)
                .when()
                .post("/pet");
        return response;
    }

    public static Response getPet(long petId) {
        Response response = given()
                .spec(SpecFactory.petstoreBaseSpec())
                .pathParam("petId", petId)
                .when()
                .get("/pet/{petId}");
        return response;
    }

    public static Response updatePet(PetstorePet payload) {
        Response response = given()
                .spec(SpecFactory.jsonSpec())
                .log().all()
                .body(payload)
                .when()
                .put("/pet");
        return response;
    }

    public static Response deletePet(long petId) {
        Response response = given()
                .spec(SpecFactory.petstoreBaseSpec())
                .pathParam("petId", petId)
                .when()
                .delete("/pet/{petId}");
        return response;
    }

    public static Response uploadPetImage(long petId, File imageFile) {
        Response response = given()
                .spec(SpecFactory.petstoreBaseSpec())
                .pathParam("petId", petId)
                .multiPart("file", imageFile)
                .when()
                .post("/pet/{petId}/uploadImage");
        return response;
    }
}
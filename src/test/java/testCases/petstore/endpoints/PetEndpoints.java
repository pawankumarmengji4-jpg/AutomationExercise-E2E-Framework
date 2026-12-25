package testCases.petstore.endpoints;

import static io.restassured.RestAssured.given;

import java.io.File;

import api.specification.SpecFactory;
import io.restassured.response.Response;

public class PetEndpoints {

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
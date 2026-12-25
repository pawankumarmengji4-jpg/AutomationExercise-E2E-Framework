package testCases.petstore.testcases;

import java.io.File;

import org.testng.annotations.Test;

import api.specification.SpecFactory;
import io.restassured.response.Response;
import testCases.petstore.endpoints.PetEndpoints;

public class PetUploadTest {

    @Test
    public void testUploadPetImage() {
        File imageFile = new File(System.getProperty("PetstoreUser.dir") + "/src/test/resources/pet.jpg");

        Response response = PetEndpoints.uploadPetImage(10, imageFile);

        response.then()
            .spec(SpecFactory.petstoreResponseSpec())
            .log().all();
    }
}
package testCases.petstore.testcases;

import static org.hamcrest.Matchers.lessThan;

import java.util.List;

import org.testng.Assert;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.Test;

import net.datafaker.Faker;

import api.specification.SpecFactory;
import io.restassured.response.Response;
import testCases.petstore.endpoints.PetEndpoints;
import testCases.petstore.payload.PetstorePet;

public class PetTest {

    Faker faker;
    PetstorePet petPayload;

    @BeforeClass
    public void generateTestData() {
        faker = new Faker();
        petPayload = new PetstorePet();

        petPayload.setId(faker.number().numberBetween(100000, 999999));
        petPayload.setName(faker.dog().name());
        petPayload.setStatus("available");
        petPayload.setPhotoUrls(List.of("https://example.com/pet.jpg"));
    }

    @Test(priority = 1)
    public void testCreatePet() {
        Response response = PetEndpoints.createPet(petPayload);

        response.then()
            .spec(SpecFactory.petstoreResponseSpec())
            .log().all();

        PetstorePet createdPet = response.as(PetstorePet.class);
        Assert.assertEquals(createdPet.getId(), petPayload.getId(), "Pet id mismatch");
        Assert.assertEquals(createdPet.getName(), petPayload.getName(), "Pet name mismatch");
    }

    @Test(priority = 2)
    public void testGetPet() {
        Response response = PetEndpoints.getPet(petPayload.getId());

        response.then()
            .spec(SpecFactory.petstoreResponseSpec())
            .time(lessThan(5000L))
            .log().all();

        PetstorePet responsePet = response.as(PetstorePet.class);
        Assert.assertEquals(responsePet.getName(), petPayload.getName(), "Pet name mismatch");
        Assert.assertEquals(responsePet.getStatus(), petPayload.getStatus(), "Pet status mismatch");
    }

    @Test(priority = 3)
    public void testUpdatePet() {
        petPayload.setName(faker.dog().name());
        petPayload.setStatus("sold");

        Response response = PetEndpoints.updatePet(petPayload);

        response.then()
            .spec(SpecFactory.petstoreResponseSpec())
            .log().all();

        Response responsePostUpdate = PetEndpoints.getPet(petPayload.getId());

        responsePostUpdate.then()
            .spec(SpecFactory.petstoreResponseSpec())
            .log().all();

        PetstorePet updatedPet = responsePostUpdate.as(PetstorePet.class);
        Assert.assertEquals(updatedPet.getName(), petPayload.getName(), "Update ke baad pet name mismatch");
        Assert.assertEquals(updatedPet.getStatus(), "sold", "Update ke baad pet status mismatch");
    }

    @Test(priority = 4)
    public void testDeletePet() {
        Response response = PetEndpoints.deletePet(petPayload.getId());

        response.then()
            .spec(SpecFactory.petstoreResponseSpec())
            .log().all();

        Response responseAfterDelete = PetEndpoints.getPet(petPayload.getId());

        responseAfterDelete.then()
            .statusCode(404)
            .log().all();
    }

    @Test(priority = 5)
    public void testGetPetWithInvalidId() {
        long invalidId = -1L;

        Response response = PetEndpoints.getPet(invalidId);

        response.then()
            .statusCode(404)
            .log().all();
    }
}
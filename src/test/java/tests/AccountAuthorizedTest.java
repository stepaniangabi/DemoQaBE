package tests;

import io.restassured.RestAssured;
import io.restassured.response.Response;
import io.restassured.specification.RequestSpecification;
import models.RequestAccountAuthorizedUserModel;
import org.testng.Assert;
import org.testng.annotations.Test;
import sharedData.SharedData;

public class AccountAuthorizedTest extends SharedData {
    @Test
    public void authorizedUserTest() {

        RestAssured.baseURI = "https://demoqa.com";
        RequestSpecification request = RestAssured.given();
        request.header("Content-type", "application/json");
        request.header("Accept", "application/json");

        RequestAccountAuthorizedUserModel requestBody = new RequestAccountAuthorizedUserModel(userId, "StepanianGABI24#");

        request.body(requestBody);
        Response response = request.post("/Account/v1/Authorized");
        System.out.println(response.getStatusLine());
        response.body().prettyPrint();
        Assert.assertEquals(response.getStatusCode(), 200);

        // Optional: verificăm dacă răspunsul confirmă că user-ul este autorizat
        boolean authorized = response.jsonPath().getBoolean("authorized");
        Assert.assertTrue(authorized, "User-ul nu este autorizat!");
    }
}

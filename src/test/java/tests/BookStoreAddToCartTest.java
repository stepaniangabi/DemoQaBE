package tests;

import io.restassured.RestAssured;
import io.restassured.response.Response;
import io.restassured.specification.RequestSpecification;
import models.RequestAccountUserModel;
import models.RequestGenerateTokenUserModel;
import models.RequestBookStoreAddToCartModel;
import org.testng.Assert;
import org.testng.annotations.Test;
import sharedData.SharedData;

import java.util.Collections;

public class BookStoreAddToCartTest extends SharedData {

    @Test
    public void addBookToCartTest() {
        RestAssured.baseURI = "https://demoqa.com";
        RequestSpecification request = RestAssured.given();
        request.header("Content-type", "application/json");
        request.header("Accept", "application/json");

        // ----------------------------
        // PASUL 1: Cream un user
        // ----------------------------
        String userName = "user" + System.currentTimeMillis();
        String password = "StepanianGABI24#";
        RequestAccountUserModel requestBody = new RequestAccountUserModel(userName, password);

        request.body(requestBody);
        Response response = request.post("/Account/v1/User");
        Assert.assertEquals(response.getStatusCode(), 201);

        // Salvează userId corect din răspuns
        this.userId = response.jsonPath().getString("userID");

        // ----------------------------
        // PASUL 2: Generate token
        // ----------------------------
        RequestGenerateTokenUserModel tokenBody = new RequestGenerateTokenUserModel(userName, password);
        request.body(tokenBody);
        Response response2 = request.post("/Account/v1/GenerateToken");
        Assert.assertEquals(response2.getStatusCode(), 200);

        // Salvează token-ul
        this.token = response2.jsonPath().getString("token");

        // ----------------------------
        // PASUL 3: Add book to cart
        // ----------------------------
        request.header("Authorization", "Bearer " + this.token);

        RequestBookStoreAddToCartModel addToCartRequest = new RequestBookStoreAddToCartModel(
                this.userId,
                Collections.singletonList(new RequestBookStoreAddToCartModel.Isbn("9781449331818") // ISBN valid de test
                )
        );

        request.body(addToCartRequest);
        Response response3 = request.post("/BookStore/v1/Books");

        System.out.println(response3.getStatusLine());
        response3.body().prettyPrint();

        Assert.assertEquals(response3.getStatusCode(), 201); // Success
    }
}
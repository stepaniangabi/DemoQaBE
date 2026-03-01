package tests;

import io.restassured.RestAssured;
import io.restassured.response.Response;
import io.restassured.specification.RequestSpecification;
import models.RequestAccountUserModel;
import models.RequestGenerateTokenUserModel;
import org.testng.Assert;
import org.testng.annotations.Test;
import pages.LoginPage;
import sharedData.SharedData;

public class AccountGenerateTokenUserBETest extends SharedData {
    @Test
    public void generateTokenUser() {

        RestAssured.baseURI = "https://demoqa.com";
        RequestSpecification request = RestAssured.given();
        request.header("Content-type", "application/json");
        request.header("Accept", "application/json");

        //PASUL 1: Cream un nou user
        String userName = "user" + System.currentTimeMillis();
        String password = "StepanianGABI24#";
        RequestAccountUserModel requestBody = new RequestAccountUserModel(userName, password);

        request.body(requestBody);
        Response response = request.post("/Account/v1/User");
        System.out.println(response.getStatusLine());
        response.body().prettyPrint();
        Assert.assertEquals(response.getStatusCode(), 201);


        //PASUL 2: Ne logam cu userul creat
        RequestGenerateTokenUserModel requestBody2 = new RequestGenerateTokenUserModel(requestBody.getUserName(), requestBody.getPassword());

        request.body(requestBody2);
        Response response2 = request.post("/Account/v1/GenerateToken");
        System.out.println(response2.getStatusLine());
        response2.body().prettyPrint();
        Assert.assertEquals(response2.getStatusCode(), 200);

        // Salvează token-ul și userId-ul în SharedData
        this.token = response2.jsonPath().getString("token");
        this.userId = requestBody.getUserName();
    }
}

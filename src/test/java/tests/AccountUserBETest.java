package tests;

import io.restassured.RestAssured;
import io.restassured.response.Response;
import io.restassured.specification.RequestSpecification;
import models.RequestAccountUserModel;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.Assert;
import org.testng.annotations.Test;
import pages.LoginPage;
import sharedData.SharedData;

public class AccountUserBETest extends SharedData {

    @Test
    public void accountTest(){

        RestAssured.baseURI = "https://demoqa.com";

        RequestSpecification request = RestAssured.given();
        request.header("Content-type", "application/json");
        request.header("Accept", "application/json");

        String userName = "user" + System.currentTimeMillis();
        String password = "StepanianGABI24#";
        RequestAccountUserModel requestBody = new RequestAccountUserModel(userName, password);

        //PASUL 1:cream un user
        request.body(requestBody);
        Response response = request.post("/Account/v1/User");
        System.out.println(response.getStatusLine());
        response.body().prettyPrint();
        Assert.assertEquals(response.getStatusCode(), 201);

        //PASUL 2:ne logam cu acel user creat din backend pe frontend
        LoginPage loginPage = new LoginPage(getDriver());
        loginPage.loginProcces(requestBody.getUserName(), requestBody.getPassword());

    }

}

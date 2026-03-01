package pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;

public class LoginPage extends BasePage {

    public LoginPage(WebDriver driver) {
        super(driver);
    }

    @FindBy(id = "userName")
    private WebElement userNameElement;

    @FindBy(id = "password")
    private WebElement passwordElement;

    @FindBy(id = "login")
    private WebElement loginElement;

    public void loginProcces(String userName, String password){

        userNameElement.sendKeys(userName);
        passwordElement.sendKeys(password);
        loginElement.click();

    }
}

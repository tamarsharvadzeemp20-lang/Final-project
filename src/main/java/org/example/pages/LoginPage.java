package org.example.pages;

import org.example.BasePage;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;

public class LoginPage extends BasePage {


    @FindBy(id = "user")
    WebElement  usernameField;
    @FindBy (id = "password")
    WebElement passwordFiel;
    @FindBy (id = "login-continue")
    WebElement continueButton;



    public LoginPage(WebDriver driver){
        super (driver);
    }

    public void Login(String username, String password){
       sendKey(usernameField, username);
       sendKey(passwordFiel, password);


}

    public boolean isContinueButtonEnabled(){
        return continueButton.isEnabled();
    }
    public boolean isLoginElementsVisible(){
        waitForElementsToBeVisible(usernameField);
        waitForElementsToBeVisible(passwordFiel);
        return usernameField.isDisplayed() && passwordFiel.isDisplayed();
    }

}

package org.example.pages;

import org.example.BasePage;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.interactions.Actions;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import javax.swing.*;
import java.time.Duration;

public class LandingPage extends BasePage {


    @FindBy(id = "signIn")
    WebElement logInBtn;
    @FindBy(id = "language-select")
    WebElement languageBtn;
    @FindBy(id = "language-menu-item-ka")
    WebElement georgianLang;
    @FindBy(id = "language-menu-item-ru")
    WebElement russianLang;
    @FindBy(id = "get-app")
    WebElement getTheApp;
    @FindBy(xpath = "//img[@alt='App QR']")
    WebElement getQr;
    @FindBy(xpath = "//div[@id='close-download-app']//*[name()='svg']")
    WebElement closeDownloadAppBtn;
    @FindBy(id = "doc-legalArchive")
    WebElement legalArchive;
    @FindBy(xpath = "//a[normalize-space()='Get your card']")
    WebElement getYourCard;


    public LandingPage(WebDriver driver) {
        super(driver);
    }

    public void clickLogin() {
        waitForElementsToBeClickable(logInBtn);
        click(logInBtn);
    }

    public void clickLanguage() {
        waitForElementsToBeClickable(languageBtn);
        click(languageBtn);
    }

    public void chooseLanguageKa() {
        waitForElementsToBeClickable(georgianLang);
        click(georgianLang);
    }
    public void chooseLanguageRu() {
        waitForElementsToBeClickable(russianLang);
        click(russianLang);
    }

    public String buttonName() {
        return getText(getTheApp);

    }

    public WebElement getTheElementTransalation() {
        return getTheApp;
    }

    public void clickGetTheApp() {
        waitForElementsToBeClickable(getTheApp);
        click(getTheApp);

    }

    public boolean qrIsVisible() {
        waitForElementsToBeVisible(getQr);
        return getQr.isDisplayed();
    }

    public void closeQrCodeWindow() {
        waitForElementsToBeVisible(closeDownloadAppBtn);
        click(closeDownloadAppBtn);
    }

    public boolean getTheAppBtn() {
        waitForElementsToBeClickable(getTheApp);
        return getTheApp.isEnabled();
    }

    public void scrollToLegalArchive() {
        new Actions(driver)
                .scrollToElement(legalArchive)
                .perform();
    }

    public void clickOnLegalArchive() {
        waitForElementsToBeVisible(legalArchive);
        click(legalArchive);
    }

    public void clickOnGetYourCard() {
        waitForElementsToBeVisible(getYourCard);
        click(getYourCard);
    }

    public void scrollToGetYourCard() {
        new Actions(driver)
                .scrollToElement(getYourCard)
                .perform();
    }
}
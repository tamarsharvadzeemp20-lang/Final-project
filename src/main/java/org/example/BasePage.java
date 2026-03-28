package org.example;

import org.example.utils.ConfigReader;
import org.example.utils.Utils;
import org.openqa.selenium.By;
import org.openqa.selenium.TimeoutException;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.PageFactory;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.time.Duration;

public class BasePage {
    protected WebDriver driver;
    protected WebDriverWait wait;


    public BasePage(WebDriver driver) {
        this.driver = driver;
        this.wait = new WebDriverWait(driver, Duration.ofSeconds(ConfigReader.getLong("wait")));
        PageFactory.initElements(driver, this);

    }

    public String getCurrentUrl() {
        return driver.getCurrentUrl();
    }

    public void waitForElementsToBeClickable(WebElement locator) {
        wait.until(ExpectedConditions.elementToBeClickable(locator));

    }

    public void waitForElementsToBeVisible(WebElement locator) {
        wait.until(ExpectedConditions.visibilityOf(locator));

    }

    public void sendKey(WebElement locator, String text) {
        waitForElementsToBeVisible(locator);
        locator.sendKeys(text);
        Utils.logInfo("send sendKey was " + text);
    }

    public void click(WebElement locator) {
        waitForElementsToBeClickable(locator);
        locator.click();
        Utils.logInfo("clicked on " + locator);
    }

    public String getText(WebElement locator) {
        waitForElementsToBeVisible(locator);
        Utils.logInfo("get text from :  " + locator.getText());
        return locator.getText();
    }

    public void waitBeforeUrlContains(String urlPart) {
        wait.until(ExpectedConditions.urlContains(urlPart));
    }

    public void waitBeforeText(WebElement locator, String expText) {
        wait.until(ExpectedConditions.textToBePresentInElement(locator, expText));
    }
    public void acceptCookies() {
     By cookieBtn = By.cssSelector (".ch2-allow-all-btn");
        try {
            WebElement acceptCookieBtn = wait.until(
                    ExpectedConditions.elementToBeClickable(cookieBtn)
            );
            acceptCookieBtn.click();
        } catch (TimeoutException e) {
            System.out.println("There was no cookie pop up");
        }
    }
}
package org.example.pages;

import org.example.BasePage;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;

public class LegalArchivePage extends BasePage {
    @FindBy(id ="document-44")
    WebElement documentInEn;
    @FindBy(id ="document-45")
    WebElement documentInGe;
    @FindBy(id ="document-46")
    WebElement documentInRu;


    public LegalArchivePage(WebDriver driver) {
        super(driver);
    }


    public boolean isDocumentInEnPresent(){
        waitForElementsToBeClickable(documentInEn);
        return documentInEn.isDisplayed();
    }
    public boolean isDocumentInGePresent(){
        waitForElementsToBeClickable(documentInGe);
        return documentInGe.isDisplayed();
    }
    public boolean isDocumentInRuPresent(){
        waitForElementsToBeClickable(documentInRu);
        return documentInRu.isDisplayed();
    }


}

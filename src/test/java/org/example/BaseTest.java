package org.example;

import org.example.pages.LandingPage;
import org.example.utils.ConfigReader;
import org.example.utils.DriverManager;
import org.example.utils.Utils;
import org.openqa.selenium.WebDriver;
import org.testng.Assert;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeMethod;

public class BaseTest {
    protected WebDriver driver;

    @BeforeMethod
    public void setUp(){

        driver = DriverManager.getDriver();
        driver.manage().window().maximize();
        driver.get(ConfigReader.get("base.url"));
        BasePage basePage = new BasePage(driver);
        basePage.acceptCookies();
        Utils.logInfo("Next test started navigate to : "+ ConfigReader.get("base.url"));




    }

    @AfterMethod
    public void tearDown(){
        DriverManager.quit();

    }


    public void assertString(String act, String exp){
        Assert.assertEquals(act,exp, "Url's are different" );
        Utils.logInfo("*ASSERTION*: act: [ " + act + " ] and exp: [ " + exp + "]");

    }


}

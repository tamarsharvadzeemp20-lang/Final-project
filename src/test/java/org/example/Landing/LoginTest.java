package org.example.Landing;

import org.example.BaseTest;
import org.example.pages.LandingPage;
import org.example.pages.LoginPage;
import org.example.utils.Utils;
import org.testng.Assert;
import org.testng.annotations.Test;

public class LoginTest extends BaseTest {

//ვამოწმებ შეძლბს თუ არა მომხმარებელი დალოგინებას პაროლის გარეშე.
// ლენდინგ ფეიჯიდან გადამყავს დალოგინებაზე, შევამოწმე რამდენად სწორად გადავიდა და შევიყვანე მხოლოდ სახელი,
// გაგრძელების ღილაკი არ უნდა გააქტიურდეს, რადგან არ აქტიურდება შესაბამისად მომხმარებელი ვერ დალოგინდება
    @Test
    public void loginWithoutPassword () {
        LandingPage landingPage = new LandingPage(driver);
        LoginPage loginPage = new LoginPage(driver);

        landingPage.clickLogin();
        Assert.assertTrue(loginPage.getCurrentUrl().contains("signin"),"Wrong url");
        Utils.logPass("Url is correct");
        loginPage.Login("t.sharvadze@emoney.ge", "");
        Assert.assertFalse(loginPage.isContinueButtonEnabled(),"button is enabled");
        Utils.logPass("Continue button was disabled");


    }
}


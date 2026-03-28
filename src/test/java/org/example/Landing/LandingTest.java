package org.example.Landing;

import org.example.BaseTest;
import org.example.pages.LandingPage;
import org.example.pages.LoginPage;
import org.example.utils.Utils;
import org.testng.Assert;
import org.testng.annotations.Test;

public class LandingTest extends BaseTest {
//ვამოწმებ ენის ცვლილებას ლენდინგ ფეიჯზე, შესამოწმებლად ვიყენებ ლინკის ცვლილებას და ასევე ღილაკის სახელის ცვლილებას
// რადგან ტესტი ძალიან სწრაფად ეშვება გავწერე ვეითები რომ მოასწრს ლინკმა და გვერდმა ცვლილება
    @Test
    public void languageChange() {
        LandingPage landingPage = new LandingPage(driver);

        landingPage.clickLanguage();
        landingPage.chooseLanguageKa();

        landingPage.waitBeforeUrlContains("ka");
        Assert.assertTrue(landingPage.getCurrentUrl().contains("ka"),"Link does not contain Ka");
        Utils.logPass("Url contains Ka");


        landingPage.waitBeforeText(landingPage.getTheElementTransalation(), "გადმოწერე");
        assertString(landingPage.buttonName(), "გადმოწერე");
        Utils.logPass("The button name changed to georgian version");


    }
// ვამოწმებ QR-ისა გამოჩენას  და ჩახურვას, როდესაც QR ჩანს get the app ღილაკი არ არის დაჭერადი,
// შესაბამისად როდესაც ღილაკი გახდება დაჭერადი QR-ის ფანჯარა გათიშული იქნება
    @Test
    public void getTheAppBtnTest() {


    LandingPage landingPage = new LandingPage(driver);

    landingPage.clickGetTheApp();
    Assert.assertTrue(landingPage.qrIsVisible(),"Qr code is not visible");
    Utils.logPass("Qr code is visible");
    landingPage.closeQrCodeWindow();
    Assert.assertTrue(landingPage.getTheAppBtn(),"The button was not found, this means QR pop up was not closed");
    Utils.logPass("Qr code is closed");


}

// ამ ტესტ ქეისში ვამოწმებ, რომ როდესაც მომხმარებელი არ არის დალოგინებული,
// Get your card ღილაკზე დაჭერისას იგი უნდა გადამისამართდეს login გვერდზე
// და არა ბარათის შეძენის გვერდზე
@Test
    public void getYourCardTest (){
        LandingPage landingPage = new LandingPage(driver);
        LoginPage loginPage = new LoginPage(driver);

        landingPage.scrollToGetYourCard();
        landingPage.clickOnGetYourCard();

        Assert.assertTrue(loginPage.getCurrentUrl().contains("signin"),"Url code is incorrect");
        Utils.logPass("Url contains Signin, which means user is still on log in page");
        Assert.assertTrue(loginPage.isLoginElementsVisible(),"Elements are not visible");
        Utils.logPass("Email and password fields are visible");

}
}
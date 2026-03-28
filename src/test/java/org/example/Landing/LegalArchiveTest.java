package org.example.Landing;

import jdk.jshell.execution.Util;
import org.example.BaseTest;
import org.example.pages.LandingPage;
import org.example.pages.LegalArchivePage;
import org.example.utils.Utils;
import org.testng.Assert;
import org.testng.annotations.Test;

public class LegalArchiveTest extends BaseTest {
    //ტესტში: მომხმარებელი გადადის ლეგალ არქივის გვერდზე, დეფოლტად ინგლისური ენაა
    // ამოწმებს დოკუმენტებში არის თუ არა ის დოკუმენტი რომელიც მინდა  შემდეგ ცვლის ენას,
    // და ამოწმებს იმავე დოკუმენტი იქნება თუ არა ინგლისურ და რუსულ ენაზე.
    // ლოგიკა დოკუმენტის id ების არის აწყობილი ისე, რომ ერთი და იმავე დოკუმენტს სხვადასხვა ენაზე აქვს სხვადასხვა id,
    //მაგრამ აიდი იზრდება მხოლოდ ერთით, ანუ თუ დოკუმენტი ინგლისურად არის document1, ქართულად იქნება document2, რუსულად-document3
    //ყველა დოკუმენტზე არის მსგავსი ლოგიკა გაწერილი

    @Test
    public void legalArchiveDocumentTest() {
        LandingPage landingpage = new LandingPage(driver);
        LegalArchivePage legalArchivePage = new LegalArchivePage(driver);


        landingpage.scrollToLegalArchive();
        landingpage.clickOnLegalArchive();

        Assert.assertTrue(legalArchivePage.isDocumentInEnPresent(),"Document was not found on english language");
        Utils.logPass("Document was found on english language");

        landingpage.clickLanguage();
        landingpage.chooseLanguageKa();
        landingpage.waitBeforeUrlContains("ka");
        Assert.assertTrue(legalArchivePage.isDocumentInGePresent(),"Document was not found in Georgian language");
        Utils.logPass("Document was found on Georgian language");

        landingpage.clickLanguage();
        landingpage.chooseLanguageRu();
        landingpage.waitBeforeUrlContains("ru");

        Assert.assertTrue(legalArchivePage.isDocumentInRuPresent(),"Document was not found on Russian language");
        Utils.logPass("Document was found on Russian language");



    }
}

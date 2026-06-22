package tests;

import Utils.Assertions;
import Utils.BaseSetup;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Test;
import pages.HomePage;

public class TwitchHomePageTest extends BaseSetup {

    HomePage homePage;

    Assertions assertions;


    @BeforeMethod
    public void TwitchHomePage() {
        homePage = new HomePage(driver);
        assertions = new Assertions();
    }

    @Test(description = "1 | Verify Twitch Stream Channel Page Screen", priority = 0)
    public void verifyTwitchStreamChannelPage()
    {
        homePage.clickBrowserLayoutOption();
        homePage.clickBrowseButton();
        homePage.clickSearchField();
        homePage.enterSearchValueInSearchField("StarCraft II");
        homePage.clickStarCraftSearchResult();
        homePage.scrollDownTimes(2);
        homePage.scrollUp();
        homePage.clickStreamChannel(1);
        if(!homePage.skipAd())
        {
            homePage.clickOnVideoOverlay();
        }
        assertions.assertTrue(homePage.checkSettingsButton());
        assertions.assertAll();
    }
}

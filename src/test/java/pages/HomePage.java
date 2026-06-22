package pages;

import Listeners.TestListener;
import Utils.ActionDriver;
import Utils.BaseSetup;
import Utils.PropertiesFile;
import com.aventstack.extentreports.Status;
import io.appium.java_client.android.AndroidDriver;
import io.appium.java_client.pagefactory.AppiumFieldDecorator;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;
import org.w3c.dom.html.HTMLObjectElement;

import java.util.List;

public class HomePage extends ActionDriver {

    WebDriver driver;
    Logger logger = LogManager.getLogger(HomePage.class);
    PropertiesFile propertiesFile;

    public HomePage(WebDriver driver) {
        super(driver);
        PageFactory.initElements(new AppiumFieldDecorator(driver), this);
        this.driver = driver;
    }

    @FindBy(xpath = "//button[contains(@class,'InjectLayout')]//img[contains(@alt,'Browser')]")
    private WebElement selectBrowserLayout;

    @FindBy(xpath = "//div[text()='Browse']")
    private WebElement browseButton;

    @FindBy(xpath = "//input[@type='search']")
    private WebElement searchField;

    @FindBy(xpath = "(//p[@title='StarCraft II'])[1]")
    private WebElement starcraftSearchResult;

    @FindBy(xpath = "//img[@class='tw-image']")
    private List<WebElement> channels;

    @FindBy(xpath = "(//div[@data-a-target='player-overlay-click-handler' and @role='presentation'])[2]")
    private WebElement streamOverlay;

    @FindBy(xpath = "//button[@aria-label='Settings']")
    private WebElement settingsButton;

    @FindBy(xpath = "//a[translate(text(), 'SKIP', 'skip') = 'skip']]")
    private WebElement skipAdButton;


    public HomePage clickBrowserLayoutOption() {
        TestListener.test.log(Status.INFO, "Select Browser Layout on Desktop");
        click(selectBrowserLayout);
        return this;
    }

    public HomePage clickBrowseButton() {
        TestListener.test.log(Status.INFO, "Click browse button");
        click(browseButton);
        return this;
    }

    public HomePage clickSearchField() {
        TestListener.test.log(Status.INFO, "Clicking on search field");
        click(searchField);
        return this;
    }

    public HomePage enterSearchValueInSearchField(String searchValue) {
        TestListener.test.log(Status.INFO, "Enter search value in search field");
        type(searchField, searchValue);
        return this;
    }

    public HomePage clickStarCraftSearchResult()
    {
        TestListener.test.log(Status.INFO, "Clicking starcraft search result");
        click(starcraftSearchResult);
        return this;
    }
    public HomePage clickStreamChannel(int channelIndex)
    {
        TestListener.test.log(Status.INFO,"Clicking streamer channel feed");
        if(isDisplayed(channels.get(channelIndex))) {
            click(channels.get(channelIndex));
        }
        return this;
    }

    public HomePage scrollToChannelByIndex(int i)
    {
        TestListener.test.log(Status.INFO,"scrolling to channel by index");
        scroll(channels.get(i));
        return this;
    }

    public HomePage clickOnVideoOverlay()
    {
        TestListener.test.log(Status.INFO,"Hovering over stream overlay");
        click(streamOverlay);
        return this;
    }

    public boolean checkSettingsButton()
    {
        TestListener.test.log(Status.INFO,"Check presence for video settings button");
        return isDisplayed(settingsButton);
    }

    public boolean skipAd()
    {
        TestListener.test.log(Status.INFO,"Skipping Ad");
        if(isDisplayed(skipAdButton))
        {
            click(skipAdButton);
        }
        return isDisplayed(skipAdButton);
    }
}

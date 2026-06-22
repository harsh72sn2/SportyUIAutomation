package Utils;

import com.aventstack.extentreports.ExtentTest;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;
import org.openqa.selenium.Dimension;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;
import org.openqa.selenium.firefox.FirefoxDriver;
import org.openqa.selenium.firefox.FirefoxOptions;
import org.openqa.selenium.firefox.FirefoxProfile;
import org.testng.ITestResult;
import org.testng.annotations.*;
import Listeners.TestListener;

import java.util.HashMap;
import java.util.Map;


@Listeners({TestListener.class})
public class BaseSetup {

    public WebDriver driver;
    private static Logger logger = LogManager.getLogger(BaseSetup.class);

    private static String fileLocation = System.getProperty("user.dir") + "/TestReport" + "/Images/";


    @BeforeClass
    @Parameters({"browser", "url","headless"})
        public void setupTest(@Optional("mobile") String browser, @Optional("https://www.twitch.tv/") String url, @Optional("false") String headless){
        String downloadFilePath=System.getProperty("user.dir")+"/src/main/resources/";
        ExtentTest classLevelTest = TestListener.extent.createTest(getClass().getSimpleName());
        TestListener.classLevelLog = classLevelTest;
        if (browser.equalsIgnoreCase("chrome")) {
            HashMap<String, Object> chromePrefs = new HashMap<String, Object>();
            chromePrefs.put("download.default_directory", downloadFilePath);
            chromePrefs.put("browser.set_download_behavior", "{ behavior: 'allow' , downloadPath: '"+downloadFilePath+"'}");

            ChromeOptions chromeOptions = new ChromeOptions();
            chromeOptions.addArguments("disable-infobars");
            chromeOptions.addArguments("--start-maximized");
            chromeOptions.addArguments("--disable-notifications");
            chromeOptions.addArguments("--start-fullscreen");
            chromeOptions.addArguments("Ã¢â‚¬â€œ-disable-dev-shm-usage");
            chromeOptions.addArguments("--no-sandbox");
            chromeOptions.addArguments("--disable-notifications");
            chromeOptions.setExperimentalOption("prefs", chromePrefs);
            Dimension d = new Dimension(1382, 744);
            if(headless.equalsIgnoreCase("true"))
                chromeOptions.addArguments("--headless");
            driver = new ChromeDriver(chromeOptions);
            driver.manage().window().setSize(d);
        }
        else if (browser.equalsIgnoreCase("firefox")) {
            FirefoxProfile profile = new FirefoxProfile();
            profile.setPreference("intl.accept_languages", "fr");  // Setting the locale language to accept French
            profile.setPreference("plugin.state.flash", 0);
            profile.setPreference("plugin.disable_full_page_plugin_for_types", "application/pdf,application/vnd.adobe.xfdf,application/vnd.fdf,application/vnd.adobe.xdp+xml");// Disabling Flash using Firefox profile
// More profile settings can be set using statements like above
            FirefoxOptions firefoxOptions = new FirefoxOptions();
            firefoxOptions.addArguments("--start-fullscreen");
            firefoxOptions.addArguments("--start-maximized");
            firefoxOptions.addArguments("--disable-notifications");
            firefoxOptions.addArguments("--disable-extensions");
            firefoxOptions.addArguments("--window-position=-32000,-32000");
            firefoxOptions.addArguments("--disable-gpu");
            firefoxOptions.addArguments("disable-gpu");
            firefoxOptions.setProfile(profile);
            firefoxOptions.setCapability("browser", "Firefox");
//            firefoxOptions.setCapability("os", "Windows");
//            firefoxOptions.addArguments("plugin.disable_full_page_plugin_for_types", "application/pdf,application/vnd.adobe.xfdf,application/vnd.fdf,application/vnd.adobe.xdp+xml");
            if(headless.equalsIgnoreCase("true"))
                firefoxOptions.addArguments("--headless");
            driver= new FirefoxDriver(firefoxOptions);
        }
        else if(browser.equalsIgnoreCase("mobile"))
        {
            HashMap<String, Object> chromePrefs = new HashMap<String, Object>();
            Map<String, String> mobileEmulation = new HashMap<>();
            mobileEmulation.put("deviceName", "Nexus 5");


            chromePrefs.put("download.default_directory", downloadFilePath);
            chromePrefs.put("browser.set_download_behavior", "{ behavior: 'allow' , downloadPath: '"+downloadFilePath+"'}");

            ChromeOptions chromeOptions = new ChromeOptions();
            chromeOptions.addArguments("disable-infobars");
            chromeOptions.addArguments("--disable-notifications");
            chromeOptions.addArguments("Ã¢â‚¬â€œ-disable-dev-shm-usage");
            chromeOptions.addArguments("--start-maximized");
            chromeOptions.addArguments("--no-sandbox");
            chromeOptions.addArguments("--disable-notifications");
            chromeOptions.setExperimentalOption("prefs", chromePrefs);
            chromeOptions.setExperimentalOption("mobileEmulation", mobileEmulation);
            if(headless.equalsIgnoreCase("true"))
                chromeOptions.addArguments("--headless");
            driver = new ChromeDriver(chromeOptions);
        }
        driver.get(url);
        if(!headless.equalsIgnoreCase("true") && !browser.equals("mobile"))
            getDriver().manage().window().maximize();
        logger.info("initiated " + getClass());
    }

    @AfterClass
    public void teardown() {
            driver.quit();
    }

    public synchronized WebDriver getDriver() {
        return driver;
    }

    @BeforeMethod(alwaysRun = true)
    public void createTestName(ITestResult result){
        ExtentTest extentTest = TestListener.classLevelLog.createNode(result.getMethod().getMethodName(),result.getMethod().getDescription());
        TestListener.test = extentTest;
        TestListener.test.info("Started execution");
    }

}



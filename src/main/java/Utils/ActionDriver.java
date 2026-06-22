package Utils;

import Listeners.TestListener;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;
import org.openqa.selenium.*;
import org.openqa.selenium.interactions.Actions;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.Select;
import org.openqa.selenium.support.ui.WebDriverWait;


import java.time.Duration;
import java.util.List;
import java.util.Set;


import static org.openqa.selenium.support.ui.ExpectedConditions.visibilityOf;


public class ActionDriver extends Waits{

    private WebDriver driver;
    private String sourceDirectory;
    private WebDriverWait wait;
    private Actions actions;
    private Select select;
//    private ATUTestRecorder recorder;prachi
private static Logger log= LogManager.getLogger(ActionDriver.class);

     public ActionDriver(WebDriver driver) {
        super(driver);
        this.driver = driver;
         actions = new Actions(driver);
     }

    public void click(WebElement element) {
        log.info( "Clicking on element : " + element);
        waitForElementToBeClickable(element).click();
    }

    public void type(WebElement element, String value){
        log.info( "typing text to the element: " + element+", and value: "+value);
        waitForElementToBeClickable(element).sendKeys(value);
    }

    public boolean verifyText(WebElement element, String value) {
        log.info( "verifying text : " + element+", and expected value value: "+value );
        return waitForElementVisible(element).getText().trim().equals(value);
    }

    public void selectDropDownValue(WebElement element, List<WebElement> elements, String value) {
        log.info( "selecting value from the dropdown: "+value);
        waitForElementToBeClickable(element).click();
        List<WebElement> list = elements;
        for (WebElement val : list) {
            if (val.getText().equals(value)) {
                val.click();
                break;
            }
        }
    }

    public void selectDropDownValueUsingSelect(WebElement element, String value){
        element.click();
        //element.sendKeys();
        log.info( "selecting value from the dropdown: "+value);
        select = new Select(element);
        select.selectByVisibleText(value);
    }

    public void hoverOnElement(WebElement element){
        log.info( "hovering on element");
        waitForElementVisible(element);
        actions.moveToElement(element).perform();
    }

    public String getAttribute(WebElement element, String attributeName){
        log.info( "getting attribute: "+attributeName);
        String elementText = waitForElementVisible(element).getAttribute(attributeName).trim();
        log.info( "Returning attribute value : " + elementText);
        return elementText;
    }

    public void selectRadioButton(WebElement element,String value){
        log.info( "selecting radio button: "+value);
        if(isSelected(element)){
            return;
        } else {
            element.click();
        }
     }

    public void selectCheckBox(WebElement element){
        log.info( "selecting checkbox");
        if(isSelected(element)){
            return;
        } else {
            element.click();
        }
    }

    public boolean isEnabled(WebElement element){
        log.info( "checking whether element is enabled or not");
        boolean enable = false;
        try {
            element.isEnabled();
            enable = true;
        } catch(Exception e) {
            log.info( "Element is not present, please check locator");
        }
        return enable;
    }

    public boolean isDisplayed(WebElement element){
        log.info( "checking whether element is displayed or not");
        boolean display = false;
        try {
            waitForElementVisible(element).isDisplayed();
            display = true;
        } catch(Exception e) {
            log.info( "Element is not present, please check locator");
        }
        return display;
    }

    public boolean isSelected(WebElement element){
        log.info( "checking whether element is selected or not");
        boolean select = false;
        try {
            waitForElementVisible(element).isSelected();
            select = true;
        } catch(Exception e) {
            log.info( "Element is not present, please check locator");
        }
        return select;
    }

    public String getText(WebElement element) {
        log.info( "getting text for element");
        String elementText = waitForElementVisible(element).getText().trim();
        log.info( "Returning the text: " + elementText);
        return elementText;
    }

    public void refreshPage() {
        log.info( "refreshing the page");
         driver.navigate().refresh();
    }

    public void navigateBack() {
        log.info( "navigating back");
        driver.navigate().back();
        log.info( "navigated to url: "+driver.getCurrentUrl());
    }

    public void navigateForward(){
        log.info( "navigating forward");
        driver.navigate().forward();
        log.info( "navigated to url: "+driver.getCurrentUrl());
    }

    public void deleteCookies(){
        log.info( "deleting cookies");
        driver.manage().deleteAllCookies();
    }

    public boolean isAlertPresent(){
        log.info( "checking whether alert is present or not");
        try
        {
            driver.switchTo().alert();
            return true;
        }
        catch (NoAlertPresentException Ex)
        {
            return false;
        }
    }

    public void acceptAlert(){
        log.info( "accepting the alert");
         waitForAlertToBePresent();
         driver.switchTo().alert().accept();
    }

    public void dismissAlert(){
        log.info( "dismissing the alert");
         waitForAlertToBePresent();
         driver.switchTo().alert().dismiss();
    }

    public void sendTextToAlert(String value){
        log.info( "sending text to alert: "+value);
         waitForAlertToBePresent();
         driver.switchTo().alert().sendKeys(value);
    }

    public String getTextFromAlert(){
        log.info( "getting text from alert");
         waitForAlertToBePresent();
         return driver.switchTo().alert().getText().trim();
    }

    public void closingCurrentTab(){
        log.info( "Closing the current tab");
         driver.close();
    }

    public void clickElementFromList(List<WebElement> elements, int index){
        log.info( "clicking on element");
        int count = elements.size();
        for(int i=0; i<count; i++){
            elements.get(index).click();
        }
    }

    public void mouseHoverAndClick(WebElement menu, WebElement subMenu){
        log.info( "hover on element and click");
        hoverOnElement(menu);
        click(subMenu);
    }

    public void switchWindow(){
        log.info( "switching to window");
     //    waitForWindowSizeMoreThanOne();
         String parentWindow = driver.getWindowHandle();
         Set<String> childWindows = driver.getWindowHandles();
         for(String ids: childWindows){
             if(!ids.equals(parentWindow)){
                 driver.switchTo().window(ids);
             }
         }
        log.info( "Window has been switched");
     }


    public void switchWindowByElement(WebElement element){
        log.info( "switching to window");
        //    waitForWindowSizeMoreThanOne();
        String parentWindow = driver.getWindowHandle();
        Set<String> childWindows = driver.getWindowHandles();
        for(String ids: childWindows){
            driver.switchTo().window(ids);
            if(isDisplayedCustomizedWait(2, element)){
                break;
            }
        }
        log.info( "Window has been switched");
    }

     public void parentWindow(){
         log.info( "switching to window");
         driver.switchTo().window(driver.getWindowHandle());
     }

    public WebDriver getDriver() {
        return driver;
    }

    public boolean isDisplayedCustomizedWait(int duration, WebElement element){
        wait = new WebDriverWait(driver, Duration.ofSeconds(duration));
        log.info( "checking whether element is displayed or not");
        boolean display = false;
        try {
            wait.until(visibilityOf(element)).isDisplayed();
            display = true;
        } catch(Exception e) {
            log.info( "Element is not present, please check locator");
        }
        return display;
    }

    public void clearField(WebElement element){
        log.info( "Refreshing the page");
        waitForElementToBeClickable(element).clear();
    }

    public void scroll(WebElement element){
         log.info("Scrolling upto the element");
        JavascriptExecutor js = (JavascriptExecutor) driver;
        js.executeScript("arguments[0].scrollIntoView();", element);
    }

    public void switchFrame(WebElement element){
     log.info("Switching frame");
        getDriver().switchTo().frame(element);
    }

    public void exitFrame(){
         log.info("exit from frame");
         getDriver().switchTo().defaultContent();
    }

    public void clickWithJS(WebElement element){
        log.info("click through JS");
        waitForElementToBeClickable(element);
        ((JavascriptExecutor) getDriver()).executeScript("arguments[0].click()", element);
    }

    public void waitUntilVisibleOfElement(WebElement element){
        wait.until(ExpectedConditions.visibilityOf(element));
    }

    public boolean isWebElementAvailable(List<WebElement> elementList) {
        if (elementList.size() > 0) {
            return true;
        }
        return false;
    }

    public boolean isWebElementAvailable(WebElement element) {
        try {
            waitUntilVisibleOfElement(element);
            if (element.equals(null)) {
            }
        } catch (Exception e) {
            return false;
        }
        return true;
    }

    public void scrollUp(){
        log.info("Scrolling upto the element");
        JavascriptExecutor js = (JavascriptExecutor) driver;
        js.executeScript("window.scrollTo(0, 0);", "");
    }

    public void scrollDownTimes(int times) {
        JavascriptExecutor js = (JavascriptExecutor) driver;

        for (int i = 0; i < times; i++) {
            js.executeScript("window.scrollBy(0, window.innerHeight * 0.8);");
        }
    }
//    public void startRecording(String testname)
//    {
//        DateFormat dateFormat = new SimpleDateFormat("yy-MM-dd HH-mm-ss");
//        Date date = new Date();
//        String recordpath = System.getProperty("user.dir") + "/TestReport/"+testname;
//        try
//        {
//            recorder = new ATUTestRecorder(recordpath+dateFormat.format(date),false);
//        }
//        catch(Exception e)
//        {
//            System.out.println(e.getMessage());
//        }
//        try {
//            recorder.start();
//        }
//        catch(Exception e)
//        {
//             System.out.println(e.getMessage());
//        }
//    }
//    public void stopRecording()
//    {
//        try{
//            recorder.stop();
//        }
//        catch (Exception e)
//        {
//            System.out.println(e.getMessage());
//        }
//    }
}









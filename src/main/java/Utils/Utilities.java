package Utils;

import org.apache.commons.io.FileUtils;
import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;
import org.openqa.selenium.WebDriver;
import org.testng.annotations.Optional;

import java.io.File;
import java.io.IOException;
import java.text.DateFormat;
import java.text.SimpleDateFormat;
import java.util.*;

public class Utilities {


    public static void takeScreenshot(WebDriver driver, String scpath) {
        File screenshot = ((TakesScreenshot)driver).getScreenshotAs(OutputType.FILE);
        try {
            String fileLocation = System.getProperty("user.dir") + "/TestReport/";
            Log.info("Saving the screenshot at:"+fileLocation+", with file name: "+scpath);
            FileUtils.copyFile(screenshot,  new File(fileLocation+scpath+".png"));
        } catch (IOException e) {
            e.printStackTrace();
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    public static void takeScreenshot(WebDriver driver) {
        Date date = Calendar.getInstance().getTime();
        DateFormat dateFormat = new SimpleDateFormat("yyyy-mm-dd hh:mm:ss");
        String strDate = dateFormat.format(date);
        takeScreenshot(driver, "Debug ScreenShot" + strDate);
    }

}

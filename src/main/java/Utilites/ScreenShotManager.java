package Utilites;

import org.apache.commons.io.FileUtils;
import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;
import org.openqa.selenium.WebDriver;

import java.io.File;
import java.io.IOException;

public class ScreenShotManager {

    public static String takeScreenShot(WebDriver webDriver, String testName) throws Exception {
        File src = ((TakesScreenshot) webDriver).getScreenshotAs(OutputType.FILE);
        String location = "src/ScreenShots/" + testName + ".png";
        File destination = new File(location);
        destination.getParentFile().mkdirs();
        try {
            FileUtils.copyFile(src, destination);
        } catch (IOException e) {
            throw new Exception("Couldn't copy the screenshot");
        }
        return location;
    }
}
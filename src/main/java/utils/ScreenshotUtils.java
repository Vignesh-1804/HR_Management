package utils;

import constants.FrameworkConstants;
import org.apache.commons.io.FileUtils;
import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;
import org.openqa.selenium.WebDriver;

import java.io.File;
import java.text.SimpleDateFormat;
import java.util.Date;

public class ScreenshotUtils {

    public static String captureScreenshot(
            WebDriver driver,
            String testName) {

        String timestamp =
                new SimpleDateFormat(
                        "yyyyMMdd_HHmmss")
                        .format(new Date());

        String path =
                FrameworkConstants
                        .SCREENSHOT_FOLDER_PATH
                        + testName
                        + "_"
                        + timestamp
                        + ".png";

        try {

            File source =
                    ((TakesScreenshot) driver)
                            .getScreenshotAs(
                                    OutputType.FILE);

            File destination =
                    new File(path);

            FileUtils.copyFile(
                    source,
                    destination);

        } catch (Exception e) {

            e.printStackTrace();
        }

        return path;
    }
}
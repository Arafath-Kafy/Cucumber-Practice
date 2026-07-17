package utils;

import org.apache.commons.io.FileUtils;
import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;

import java.io.File;
import java.io.IOException;

public class ScreenShotUtils {

    public static String captureScreenshot(String stepName) {

        String reportFolder = System.getProperty("user.dir") + "/reports/";
        String screenshotFolder = reportFolder + "screenshots/";

        new File(screenshotFolder).mkdirs();

        String fileName = stepName.replaceAll("[^a-zA-Z0-9]", "_")
                + "_"
                + System.currentTimeMillis()
                + ".png";

        String absolutePath = screenshotFolder + fileName;

        File src = ((TakesScreenshot) DriverFactory.getDriver())
                .getScreenshotAs(OutputType.FILE);

        try {
            FileUtils.copyFile(src, new File(absolutePath));
        } catch (IOException e) {
            e.printStackTrace();
        }

        // VERY IMPORTANT
        return "screenshots/" + fileName;
    }
}
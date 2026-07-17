package utils;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.edge.EdgeDriver;
import org.openqa.selenium.edge.EdgeOptions;

public class DriverFactory {

    private static WebDriver driver;

    public static WebDriver getDriver() {

        if (driver == null) {

            System.setProperty(
                    "webdriver.edge.driver",
                    System.getProperty("user.dir")
                            + "/dependency/msedgedriver.exe"
            );

            EdgeOptions options = new EdgeOptions();

            options.addArguments("--guest");

            driver = new EdgeDriver(options);

            driver.manage().window().maximize();
        }

        return driver;
    }

    public static void quitDriver() {

        if (driver != null) {
            driver.quit();
            driver = null;
        }
    }
}
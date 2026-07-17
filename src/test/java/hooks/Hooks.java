package hooks;

import com.aventstack.extentreports.MediaEntityBuilder;
import io.cucumber.java.After;
import io.cucumber.java.Before;
import io.cucumber.java.Scenario;
import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;
import org.openqa.selenium.WebDriver;
import utils.DriverFactory;
import utils.ExtentManager;
import utils.ReportUtils;
import utils.ScreenShotUtils;

public class Hooks {

    private WebDriver driver;

    @Before
    public void setup(Scenario scenario) {

        System.out.println("Browser Starting...");

        driver = DriverFactory.getDriver();

        ExtentManager.setTest(
                ExtentManager.getExtentReports()
                        .createTest(scenario.getName())
        );
    }


    @After
    public void tearDown(Scenario scenario) {

        try {

            if (scenario.isFailed()) {

                // Attach screenshot to Cucumber report
                byte[] screenshot = ((TakesScreenshot) driver)
                        .getScreenshotAs(OutputType.BYTES);

                scenario.attach(screenshot, "image/png", "FAILED");

                // Attach screenshot to Extent Report
                if (ExtentManager.getTest() != null) {

                    String screenshotPath =
                            ScreenShotUtils.captureScreenshot("Scenario_Failed");

                    ExtentManager.getTest().fail(
                            "Scenario Failed",
                            MediaEntityBuilder
                                    .createScreenCaptureFromPath(screenshotPath)
                                    .build()
                    );
                }

            } else {

                if (ExtentManager.getTest() != null) {
                    ExtentManager.getTest().pass("Scenario Passed");
                }
            }

        } catch (Exception e) {
            e.printStackTrace();

        } finally {

            if (driver != null) {
                driver.quit();
                System.out.println("Browser closed successfully.");
            }

            ExtentManager.getExtentReports().flush();
            System.out.println("Extent report generated successfully.");

            ReportUtils.openExtentReport();
        }
    }
}
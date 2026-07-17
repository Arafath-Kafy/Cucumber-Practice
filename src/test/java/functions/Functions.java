package functions;

import org.openqa.selenium.*;
import utils.DriverFactory;
import utils.ReportLogger;

import java.time.Duration;

import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;


public class Functions {

    public void verifyElementVisible(String successMessageXpath) {
        try {
            boolean isVisible = waitForElement(successMessageXpath, 10, WaitCondition.VISIBLE);
            if (isVisible) {
                ReportLogger.reportPass("Check Element is Visible or not", "Element is visible: " + successMessageXpath);
            } else {
                ReportLogger.reportFail("Check Element is Visible or not","Element is not visible: " + successMessageXpath);
            }
        } catch (Exception e) {
            System.out.println("Error verifying element visibility: " + e.getMessage());
            ReportLogger.reportFail("Check Element is Visible or not","Error verifying element visibility: " + successMessageXpath);
        }
    }

    public Object getDriver() {
        return DriverFactory.getDriver();
    }

    public enum WaitCondition {
        VISIBLE,
        CLICKABLE
    }

    // Add this method inside the Functions class
    public boolean waitForElement(String locator, int seconds, WaitCondition condition) {
        try {
            WebDriverWait wait = new WebDriverWait(DriverFactory.getDriver(), Duration.ofSeconds(seconds));
            By by = By.xpath(locator);

            WebElement element;
            switch (condition) {
                case CLICKABLE:
                    element = wait.until(ExpectedConditions.elementToBeClickable(by));
                    break;
                case VISIBLE:
                default:
                    element = wait.until(ExpectedConditions.visibilityOfElementLocated(by));
                    break;
            }
        } catch (Exception e) {
            System.out.println("Error waiting for element: " + e.getMessage());
            return false;
        }
        return true;
    }


    public void navigateToUrl(String url, String websiteName) {

        try {

            DriverFactory.getDriver().get(url);
            Thread.sleep(1000); // Wait for 1 second to allow the page to load
            ReportLogger.reportPass(
                    "Open "+websiteName+ " Website",
                    "Successfully navigated to "+websiteName+" website"
            );

        } catch (Exception e) {

            ReportLogger.reportFail(
                    "Open "+websiteName+ " Website",
                    "Failed to navigate to "+websiteName+" website Error: " + e.getMessage()
            );

//            throw e; // optional but recommended
        }
    }

    public boolean validatePageTitle(String expectedTitle) {
        String actualTitle = DriverFactory.getDriver().getTitle();
        if (actualTitle != null && actualTitle.equals(expectedTitle)) {
            ReportLogger.reportPass("Validate Page Title", "Page title is as expected: " + expectedTitle);
            return true;
        } else {
            ReportLogger.reportFail("Validate Page Title", "Expected page title: " + expectedTitle + ", but found: " + actualTitle);
            return false;
        }
    }


    public void closeBrowser() {

        DriverFactory.quitDriver();
    }

    public boolean checkElementPresent(String locator) {

        try {

            DriverFactory.getDriver().findElement(By.xpath(locator));

            return true;

        } catch (NoSuchElementException e) {

            return false;
        }
    }

    public String getText(String locator) {

        return DriverFactory.getDriver()
                .findElement(By.xpath(locator))
                .getText();
    }

    public boolean isElementVisible(String locator) {

        return DriverFactory.getDriver()
                .findElement(By.xpath(locator))
                .isDisplayed();
    }

    public boolean isElementPresent(String locator) {

        return DriverFactory.getDriver()
                .findElement(By.xpath(locator))
                .isEnabled();
    }

    public void click(String locator) {

        DriverFactory.getDriver()
                .findElement(By.xpath(locator))
                .click();
    }

    public void enterText(String locator, String text) {

        DriverFactory.getDriver()
                .findElement(By.xpath(locator))
                .sendKeys(text);
    }
}
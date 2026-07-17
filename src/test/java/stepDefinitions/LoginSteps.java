package stepDefinitions;
import functions.Functions;
import io.cucumber.java.en.And;
import io.cucumber.java.en.Given;
import io.cucumber.java.en.Then;
import locators.LoginPageLocators;
import utils.ConfigReader;
import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;
import utils.ReportLogger;

public class LoginSteps{

    Functions functions = new Functions();

    @Given("user opens the browser")
    public void userOpensTheBrowser() {
        functions.navigateToUrl(ConfigReader.getProperty("baseUrl"),"Base Url");
    }

    @And("user enters credentials")
    public void userEntersCredentials() {
        functions.enterText(LoginPageLocators.usernameFieldXpath,"Username");
    }

    @And("user enters username {string}")
    public void userEntersUsername(String username) {
        try {
            functions.enterText(LoginPageLocators.usernameFieldXpath, username);
            ReportLogger.reportPass("Enter Username", "Entered username: " + username);
        } catch (Exception e) {

            ReportLogger.reportFail("Enter Username", "Failed to enter username: " + username);
        }
    }

    @And("user enters password {string}")
    public void userEntersPassword(String password) {
        try {
            functions.enterText(LoginPageLocators.passwordFieldXpath, password);
            ReportLogger.reportPass("Enter Password", "Entered password");
        } catch (Exception e) {
            ReportLogger.reportFail("Enter Password", "Failed to enter password");
        }
    }

    @Then("user clicks on the login button")
    public void userClicksOnTheLoginButton() {
        try {
            functions.click(LoginPageLocators.loginButtonXpath);
            ReportLogger.reportPass("Click Login Button", "Clicked on login button");
        } catch (Exception e) {
            ReportLogger.reportFail("Click Login Button", "Failed to click on login button");
        }
    }

    @And("user verifies the login is successful")
    public void userVerifiesTheLoginIsSuccessful() {
        try {
            functions.verifyElementVisible(LoginPageLocators.successMessageXpath);
            ReportLogger.reportPass("Verify Login", "Login is successful");
        } catch (Exception e) {
            ReportLogger.reportFail("Verify Login", "Login verification failed");
        }
    }

    @Given("user opens the sauce demo website in browser")
    public void userOpensTheSauceDemoWebsiteInBrowser() {
        functions.navigateToUrl("https://www.saucedemo.com", "Sauce Demo" );
        functions.validatePageTitle("Swag Labs");

    }
}

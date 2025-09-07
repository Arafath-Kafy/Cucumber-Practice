package stepDefinitions;

import io.cucumber.java.en.Given;
import io.cucumber.java.en.And;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.edge.EdgeOptions;

public class LoginSteps {
    WebDriver driver;


    @Given("user opens the browser")
    public void user_opens_the_browser() {
        EdgeOptions options = new EdgeOptions();
        options.addArguments("--remote-allow-origins=*");
        System.setProperty("webdriver.edge.driver","E:/Automation testing/cucumberPractice1/dependency/msedgedriver.exe");

        driver.manage().window().maximize();

        driver.get("https://google.com");


    }


    @And("user enters credentials")
    public void userEntersCredentials() {
    }
}

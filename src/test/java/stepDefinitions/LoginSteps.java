package stepDefinitions;
import io.cucumber.java.en.Given;
import setup.Setup;

public class LoginSteps extends Setup{
    @Given("user opens the browser")
    public void userOpensTheBrowser() {
        driver.get("https://google.com");
    }
}

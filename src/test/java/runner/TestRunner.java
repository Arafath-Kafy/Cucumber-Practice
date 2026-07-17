package runner;

import io.cucumber.junit.Cucumber;
import io.cucumber.junit.CucumberOptions;

import org.junit.runner.RunWith;
import utils.ReportUtils;

@RunWith(Cucumber.class)
@CucumberOptions(
        features = "src/test/resources/features",
        glue = {
                "stepDefinitions",
                "hooks"
        },
        plugin = {
                "pretty",
                "html:target/cucumber-report.html",
                "json:target/cucumber.json"
        },
        monochrome = true,
        publish = false
)
public class TestRunner {

    static {
        // Add shutdown hook to open report when JVM exits
        Runtime.getRuntime().addShutdownHook(new Thread(() -> {
            System.out.println("\n========== Test Execution Completed ==========");
            System.out.println("Opening Extent Report...\n");
            ReportUtils.openExtentReport();
        }));
    }
}
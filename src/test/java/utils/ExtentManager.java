package utils;

import com.aventstack.extentreports.ExtentReports;
import com.aventstack.extentreports.ExtentTest;
import com.aventstack.extentreports.reporter.ExtentSparkReporter;
import lombok.Getter;
import lombok.Setter;

public class ExtentManager {

    public static ExtentReports extent;

    @Getter
    @Setter
    public static ExtentTest test;

    public static ExtentReports getExtentReports() {

        if (extent == null) {

            ExtentSparkReporter spark =
                    new ExtentSparkReporter("reports/SparkReport.html");

            extent = new ExtentReports();
            extent.attachReporter(spark);

            extent.setSystemInfo("Project", "Cucumber Framework");
            extent.setSystemInfo("Tester", "Arafath");
        }

        return extent;
    }

    public static ExtentTest getTest() {
        return test;
    }
}
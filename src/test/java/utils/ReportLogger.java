package utils;

import com.aventstack.extentreports.MediaEntityBuilder;
import com.aventstack.extentreports.Status;

public class ReportLogger {

    /**
     * Formats the log message for Extent Report.
     */
    private static String formatMessage(String stepName, String message) {

        return String.format(
                "<div style='line-height:1.6;'>"
                        + "<b style='font-size:14px;'>%s</b><br>"
                        + "<span style='color:#555;'>%s</span>"
                        + "</div>",
                stepName,
                message
        );
    }

    /**
     * Logs a PASS step with screenshot.
     */
    public static void reportPass(String stepName, String message) {

        if (ExtentManager.getTest() != null) {

            String screenshotPath = ScreenShotUtils.captureScreenshot(stepName);
            String logMessage = formatMessage(stepName, message);

            try {

                ExtentManager.getTest().pass(
                        logMessage,
                        MediaEntityBuilder
                                .createScreenCaptureFromPath(screenshotPath)
                                .build()
                );

            } catch (Exception e) {

                ExtentManager.getTest().log(Status.PASS, logMessage);
            }

        } else {

            System.out.println("[PASS] " + stepName);
            System.out.println("       " + message);
        }
    }

    /**
     * Logs a FAIL step with screenshot.
     */
    public static void reportFail(String stepName, String message) {

        if (ExtentManager.getTest() != null) {

            String screenshotPath = ScreenShotUtils.captureScreenshot(stepName);
            String logMessage = formatMessage(stepName, message);

            try {

                ExtentManager.getTest().fail(
                        logMessage,
                        MediaEntityBuilder
                                .createScreenCaptureFromPath(screenshotPath)
                                .build()
                );

            } catch (Exception e) {

                ExtentManager.getTest().log(Status.FAIL, logMessage);
            }

        } else {

            System.out.println("[FAIL] " + stepName);
            System.out.println("       " + message);
        }
    }

    /**
     * Logs an INFO step without screenshot.
     */
    public static void reportInfo(String stepName, String message) {

        String logMessage = formatMessage(stepName, message);

        if (ExtentManager.getTest() != null) {

            ExtentManager.getTest().info(logMessage);

        } else {

            System.out.println("[INFO] " + stepName);
            System.out.println("       " + message);
        }
    }

    /**
     * Logs a WARNING step without screenshot.
     */
    public static void reportWarning(String stepName, String message) {

        String logMessage = formatMessage(stepName, message);

        if (ExtentManager.getTest() != null) {

            ExtentManager.getTest().warning(logMessage);

        } else {

            System.out.println("[WARNING] " + stepName);
            System.out.println("          " + message);
        }
    }

    /**
     * Logs a SKIP step.
     */
    public static void reportSkip(String stepName, String message) {

        String logMessage = formatMessage(stepName, message);

        if (ExtentManager.getTest() != null) {

            ExtentManager.getTest().skip(logMessage);

        } else {

            System.out.println("[SKIP] " + stepName);
            System.out.println("       " + message);
        }
    }
}
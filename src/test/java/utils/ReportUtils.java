package utils;

import java.awt.Desktop;
import java.io.File;
import java.io.IOException;
import java.net.URI;
import java.util.Arrays;
import java.util.List;

public class ReportUtils {

    public static void openExtentReport() {
        List<String> candidatePaths = Arrays.asList(
                "reports/SparkReport.html"
        );

        File reportFile = null;
        for (String path : candidatePaths) {
            File f = new File(path);
            if (f.exists() && f.isFile()) {
                reportFile = f;
                break;
            }
        }

        if (reportFile == null) {
            System.err.println("No HTML report found in target. Checked: " + candidatePaths);
            return;
        }

        try {
            // Prefer Desktop API
            if (Desktop.isDesktopSupported()) {
                Desktop.getDesktop().browse(reportFile.toURI());
                return;
            }

            // Fallback for Windows: use cmd start
            if (isWindows()) {
                new ProcessBuilder("cmd", "/c", "start", "\"\"",
                        reportFile.getAbsolutePath()).start();
                return;
            }

            // Generic fallback: try to open via URI
            URI uri = reportFile.toURI();
            Runtime.getRuntime().exec(new String[] { "xdg-open", uri.toString() });
        } catch (IOException e) {
            System.err.println("Failed to open report: " + reportFile.getAbsolutePath());
            e.printStackTrace();
        }
    }

    private static boolean isWindows() {
        String os = System.getProperty("os.name");
        return os != null && os.toLowerCase().contains("win");
    }
}

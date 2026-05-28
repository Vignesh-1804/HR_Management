package utils;

import com.aventstack.extentreports.ExtentReports;
import com.aventstack.extentreports.reporter.ExtentSparkReporter;
import com.aventstack.extentreports.reporter.configuration.Theme;
import constants.FrameworkConstants;

public class ExtentManager {

    private static ExtentReports extent;

    public static ExtentReports getExtentReports() {

        if (extent == null) {

            ExtentSparkReporter reporter =
                    new ExtentSparkReporter(
                            FrameworkConstants
                                    .REPORT_PATH);

            reporter.config()
                    .setDocumentTitle(
                            "QualityHR Automation Report");

            reporter.config()
                    .setReportName(
                            "Selenium Java Test Execution");

            reporter.config()
                    .setTheme(
                            Theme.DARK);

            reporter.config()
                    .setTimeStampFormat(
                            "dd-MM-yyyy hh:mm:ss a");

            extent = new ExtentReports();

            extent.attachReporter(reporter);

            extent.setSystemInfo(
                    "Framework",
                    "Selenium + TestNG");

            extent.setSystemInfo(
                    "Tester",
                    "T.K. Tharunis");

            extent.setSystemInfo(
                    "Environment",
                    "QA");

            extent.setSystemInfo(
                    "Browser",
                    "Chrome");

            extent.setSystemInfo(
                    "Operating System",
                    "Windows 11");
        }

        return extent;
    }
}
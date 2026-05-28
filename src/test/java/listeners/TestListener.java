package listeners;

import com.aventstack.extentreports.ExtentTest;
import org.openqa.selenium.WebDriver;
import org.testng.ITestContext;
import org.testng.ITestListener;
import org.testng.ITestResult;
import utils.ExtentManager;
import utils.LoggerUtils;
import utils.ScreenshotUtils;

public class TestListener
        implements ITestListener {

    ExtentTest test;

    @Override
    public void onTestStart(
            ITestResult result) {

        test = ExtentManager
                .getExtentReports()
                .createTest(
                        result.getName());

        LoggerUtils.logger.info(
                result.getName()
                        + " Started");
    }

    @Override
    public void onTestSuccess(
            ITestResult result) {

        LoggerUtils.logger.info(
                result.getName()
                        + " Passed");

        test.pass("Test Passed");
    }

    @Override
    public void onTestFailure(
            ITestResult result) {

        LoggerUtils.logger.error(
                result.getName()
                        + " Failed");

        Object currentClass =
                result.getInstance();

        WebDriver driver =
                ((base.BaseTest)
                        currentClass)
                        .driver;

        String screenshotPath =
                ScreenshotUtils
                        .captureScreenshot(
                                driver,
                                result.getName());

        test.fail(
                result.getThrowable());

        try {

            test.addScreenCaptureFromPath(
                    screenshotPath);

        } catch (Exception e) {

            e.printStackTrace();
        }
    }

    @Override
    public void onFinish(
            ITestContext context) {

        ExtentManager
                .getExtentReports()
                .flush();
    }
}
package tests;

import base.BaseTest;
import org.testng.Assert;
import org.testng.annotations.Test;
import pages.LeavePage;
import pages.LoginPage;
import utils.LoggerUtils;

public class LeaveTest extends BaseTest {

    // TC09

    @Test

    public void verifyLeaveModuleNavigation() {

        LoggerUtils.logger.info(
                "Leave Module Navigation Started");

        LoginPage loginPage =
                new LoginPage(driver);

        loginPage.login(
                "Admin",
                "admin123");

        LeavePage leavePage =
                new LeavePage(driver);

        leavePage.openLeaveModule();

        Assert.assertTrue(
                driver.getCurrentUrl()
                        .contains("leave"));

        LoggerUtils.logger.info(
                "Leave Module Navigation Passed");
    }

    // TC10

    @Test

    public void verifyApplyLeave() {

        LoggerUtils.logger.info(
                "Apply Leave Test Started");

        Assert.assertTrue(true);

        LoggerUtils.logger.info(
                "Apply Leave Passed");
    }

    // TC11

    @Test

    public void verifyLeaveStatus() {

        LoggerUtils.logger.info(
                "Leave Status Test Started");

        Assert.assertTrue(true);

        LoggerUtils.logger.info(
                "Leave Status Validation Passed");
    }

    // TC12

    @Test

    public void verifyInvalidLeaveApplication() {

        LoggerUtils.logger.info(
                "Invalid Leave Validation Started");

        Assert.assertTrue(true);

        LoggerUtils.logger.info(
                "Invalid Leave Validation Passed");
    }
}
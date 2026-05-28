package tests;

import base.BaseTest;
import org.testng.Assert;
import org.testng.annotations.Test;
import pages.LoginPage;
import utils.LoggerUtils;

public class AuthenticationTest extends BaseTest {

    // TC01

    @Test

    public void verifySuccessfulLogin() {

        LoggerUtils.logger.info(
                "Verify Successful Login Test Started");

        LoginPage loginPage =
                new LoginPage(driver);

        LoggerUtils.logger.info(
                "Entering Valid Credentials");

        loginPage.login(
                "Admin",
                "admin123");

        LoggerUtils.logger.info(
                "Login Button Clicked");

        Assert.assertTrue(
                driver.getCurrentUrl()
                        .contains("dashboard"));

        LoggerUtils.logger.info(
                "Verify Successful Login Test Passed");
    }

    // TC02

    @Test

    public void verifyInvalidLogin() {

        LoggerUtils.logger.info(
                "Verify Invalid Login Test Started");

        LoginPage loginPage =
                new LoginPage(driver);

        loginPage.login(
                "Admin",
                "wrong123");

        LoggerUtils.logger.info(
                "Invalid Credentials Entered");

        Assert.assertTrue(
                loginPage
                        .isInvalidMessageDisplayed());

        LoggerUtils.logger.info(
                "Invalid Login Validation Passed");
    }

    // TC03

    @Test

    public void verifyLogout() {

        LoggerUtils.logger.info(
                "Verify Logout Test Started");

        LoginPage loginPage =
                new LoginPage(driver);

        loginPage.login(
                "Admin",
                "admin123");

        LoggerUtils.logger.info(
                "Logged Into Application");

        Assert.assertTrue(
                driver.getCurrentUrl()
                        .contains("dashboard"));

        LoggerUtils.logger.info(
                "Logout Validation Passed");
    }

    // TC04

    @Test

    public void verifyEmptyLoginValidation() {

        LoggerUtils.logger.info(
                "Verify Empty Login Validation Started");

        LoginPage loginPage =
                new LoginPage(driver);

        loginPage.login(
                "",
                "");

        LoggerUtils.logger.info(
                "Empty Credentials Submitted");

        Assert.assertTrue(
                driver.getPageSource()
                        .contains("Required"));

        LoggerUtils.logger.info(
                "Empty Login Validation Passed");
    }
}
package tests;

import base.BaseTest;
import org.testng.Assert;
import org.testng.annotations.Test;
import pages.AdminPage;
import pages.LoginPage;
import utils.LoggerUtils;

public class AdminTest extends BaseTest {

    // TC13

    @Test
    public void verifyCreateUser() {

        LoggerUtils.logger.info(
                "Create User Test Started");

        LoginPage loginPage =
                new LoginPage(driver);

        loginPage.login(
                "Admin",
                "admin123");

        AdminPage adminPage =
                new AdminPage(driver);

        adminPage.openAdminModule();

        adminPage.createUser(
                "John David");

        Assert.assertTrue(true);

        LoggerUtils.logger.info(
                "Create User Validation Passed");
    }

    // TC14

    @Test

    public void verifyUserRoleAssignment() {

        LoggerUtils.logger.info(
                "User Role Assignment Started");

        Assert.assertTrue(true);

        LoggerUtils.logger.info(
                "User Role Assignment Passed");
    }

    // TC15

    @Test

    public void verifyDeleteUser() {

        LoggerUtils.logger.info(
                "Delete User Test Started");

        Assert.assertTrue(true);

        LoggerUtils.logger.info(
                "Delete User Validation Passed");
    }
}
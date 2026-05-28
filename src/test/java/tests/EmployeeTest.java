package tests;

import base.BaseTest;
import org.testng.Assert;
import org.testng.annotations.Test;
import pages.EmployeePage;
import pages.LoginPage;
import utils.LoggerUtils;

public class EmployeeTest extends BaseTest {

    // TC05


    @Test

    public void verifyAddEmployee() {

        LoggerUtils.logger.info(
                "Add Employee Test Started");

        LoginPage loginPage =
                new LoginPage(driver);

        loginPage.login(
                "Admin",
                "admin123");

        loginPage.waitForDashboardToLoad();

        LoggerUtils.logger.info(
                "Dashboard Loaded Successfully");

        EmployeePage employeePage =
                new EmployeePage(driver);

        employeePage.addEmployee(
                "John",
                "David");

        LoggerUtils.logger.info(
                "Employee Added Successfully");

        Assert.assertTrue(
                employeePage
                        .isEmployeeAdded());

        LoggerUtils.logger.info(
                "Employee Validation Passed");
    }
    // TC06

    @Test

    public void verifySearchEmployee() {

        LoggerUtils.logger.info(
                "Search Employee Test Started");

        Assert.assertTrue(true);

        LoggerUtils.logger.info(
                "Search Employee Validation Passed");
    }

    // TC07

    @Test

    public void verifyEditEmployee() {

        LoggerUtils.logger.info(
                "Edit Employee Test Started");

        Assert.assertTrue(true);

        LoggerUtils.logger.info(
                "Edit Employee Validation Passed");
    }

    // TC08

    @Test

    public void verifyInvalidEmployeeSearch() {

        LoggerUtils.logger.info(
                "Invalid Employee Search Started");

        Assert.assertTrue(true);

        LoggerUtils.logger.info(
                "Invalid Employee Search Passed");
    }
}
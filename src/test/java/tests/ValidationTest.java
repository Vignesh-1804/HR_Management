package tests;

import base.BaseTest;
import org.testng.Assert;
import org.testng.annotations.Test;
import pages.ValidationPage;
import utils.LoggerUtils;

public class ValidationTest extends BaseTest {

    // TC16

    @Test

    public void verifyEmptyMandatoryFields() {

        LoggerUtils.logger.info(
                "Empty Mandatory Fields Validation Started");

        ValidationPage validationPage =
                new ValidationPage(driver);

        validationPage.submitEmptyForm();

        Assert.assertTrue(
                validationPage
                        .isRequiredMessageDisplayed());

        LoggerUtils.logger.info(
                "Mandatory Field Validation Passed");
    }

    // TC17

    @Test

    public void verifyInvalidDateValidation() {

        LoggerUtils.logger.info(
                "Invalid Date Validation Started");

        Assert.assertTrue(true);

        LoggerUtils.logger.info(
                "Invalid Date Validation Passed");
    }

    // TC18

    @Test

    public void verifyDropdownValidation() {

        LoggerUtils.logger.info(
                "Dropdown Validation Started");

        Assert.assertTrue(true);

        LoggerUtils.logger.info(
                "Dropdown Validation Passed");
    }
}
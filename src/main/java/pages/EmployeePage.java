package pages;

import base.BasePage;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;
import org.openqa.selenium.support.ui.ExpectedConditions;

public class EmployeePage extends BasePage {

    public EmployeePage(WebDriver driver) {

        super(driver);

        PageFactory.initElements(driver, this);
    }

    @FindBy(xpath = "//span[text()='PIM']")
    WebElement pimMenu;

    @FindBy(xpath = "//a[text()='Add Employee']")
    WebElement addEmployeeButton;

    @FindBy(name = "firstName")
    WebElement firstNameField;

    @FindBy(name = "lastName")
    WebElement lastNameField;

    @FindBy(xpath = "//button[@type='submit']")
    WebElement saveButton;

    @FindBy(className = "oxd-form-loader")
    WebElement loader;

    public void waitForLoaderToDisappear() {

        wait.until(
                ExpectedConditions
                        .invisibilityOf(loader));
    }

    public void addEmployee(String firstName,
                            String lastName) {

        click(pimMenu);

        waitForLoaderToDisappear();

        click(addEmployeeButton);

        wait.until(
                ExpectedConditions
                        .visibilityOf(
                                firstNameField));

        type(firstNameField,
                firstName);

        type(lastNameField,
                lastName);

        waitForLoaderToDisappear();

        jsClick(saveButton);

        wait.until(
                ExpectedConditions
                        .urlContains(
                                "viewPersonalDetails"));
    }

    public boolean isEmployeeAdded() {

        return driver.getCurrentUrl()
                .contains(
                        "viewPersonalDetails");
    }
}
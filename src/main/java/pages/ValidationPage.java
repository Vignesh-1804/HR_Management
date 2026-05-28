package pages;

import base.BasePage;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;
import org.openqa.selenium.support.ui.ExpectedConditions;

public class ValidationPage extends BasePage {

    public ValidationPage(WebDriver driver) {

        super(driver);

        PageFactory.initElements(driver, this);
    }

    @FindBy(xpath =
            "//button[@type='submit']")
    WebElement submitButton;

    @FindBy(xpath =
            "//span[contains(@class,'oxd-input-field-error-message')]")
    WebElement requiredMessage;

    public void submitEmptyForm() {

        click(submitButton);
    }

    public boolean isRequiredMessageDisplayed() {

        wait.until(
                ExpectedConditions
                        .visibilityOf(
                                requiredMessage));

        return requiredMessage.isDisplayed();
    }
}
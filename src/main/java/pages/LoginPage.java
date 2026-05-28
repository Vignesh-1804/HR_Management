package pages;

import base.BasePage;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;
import org.openqa.selenium.support.ui.ExpectedConditions;

public class LoginPage extends BasePage {

    public LoginPage(WebDriver driver) {

        super(driver);

        PageFactory.initElements(driver, this);
    }

    @FindBy(name = "username")
    WebElement usernameField;

    @FindBy(name = "password")
    WebElement passwordField;

    @FindBy(xpath = "//button[@type='submit']")
    WebElement loginButton;

    @FindBy(xpath = "//h6[text()='Dashboard']")
    WebElement dashboardHeader;

    @FindBy(xpath =
            "//p[contains(@class,'alert-content-text')]")
    WebElement invalidMessage;

    public void login(String username,
                      String password) {

        wait.until(
                ExpectedConditions
                        .visibilityOf(
                                usernameField));

        type(usernameField, username);

        type(passwordField, password);

        click(loginButton);
    }

    public void waitForDashboardToLoad() {

        wait.until(
                ExpectedConditions
                        .visibilityOf(
                                dashboardHeader));
    }

    public boolean isInvalidMessageDisplayed() {

        wait.until(
                ExpectedConditions
                        .visibilityOf(
                                invalidMessage));

        return invalidMessage
                .isDisplayed();
    }
}
package pages;

import base.BasePage;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

public class AdminPage extends BasePage {

    public AdminPage(WebDriver driver) {

        super(driver);

        PageFactory.initElements(driver, this);
    }

    @FindBy(xpath = "//span[text()='Admin']")
    WebElement adminMenu;

    @FindBy(xpath = "//button[contains(.,'Add')]")
    WebElement addButton;

    @FindBy(xpath = "(//input[@class='oxd-input oxd-input--active'])[2]")
    WebElement employeeNameField;

    @FindBy(xpath = "//button[@type='submit']")
    WebElement saveButton;

    public void openAdminModule() {

        click(adminMenu);
    }

    public void createUser(String employeeName) {

        click(addButton);

        type(employeeNameField,
                employeeName);

        click(saveButton);
    }
}
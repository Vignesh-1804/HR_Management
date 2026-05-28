package pages;

import base.BasePage;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

public class DashboardPage extends BasePage {

    public DashboardPage(WebDriver driver) {

        super(driver);

        PageFactory.initElements(driver, this);
    }

    @FindBy(xpath = "//h6[text()='Dashboard']")
    WebElement dashboardText;

    @FindBy(xpath = "//span[text()='Admin']")
    WebElement adminMenu;

    @FindBy(xpath = "//span[text()='PIM']")
    WebElement pimMenu;

    @FindBy(xpath = "//span[text()='Leave']")
    WebElement leaveMenu;

    public boolean isDashboardDisplayed() {

        return dashboardText.isDisplayed();
    }

    public void openAdminModule() {

        click(adminMenu);
    }

    public void openPimModule() {

        click(pimMenu);
    }

    public void openLeaveModule() {

        click(leaveMenu);
    }
}
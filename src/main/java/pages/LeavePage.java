package pages;

import base.BasePage;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

public class LeavePage extends BasePage {

    public LeavePage(WebDriver driver) {

        super(driver);

        PageFactory.initElements(driver,this);
    }

    @FindBy(xpath = "//span[text()='Leave']")
    WebElement leaveMenu;

    public void openLeaveModule() {

        click(leaveMenu);
    }
}
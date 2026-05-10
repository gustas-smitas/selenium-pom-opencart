package pageobjects;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;

import static utils.Waiters.waitForPageTitle;

public class AccountPage extends BasePage {
    @FindBy(xpath = "//h2[text()='My Account']")
    private WebElement myAccountHeading;

    public AccountPage(WebDriver driver) {
        super(driver);
    }

    public boolean isHeadingVisible() {
        waitForPageTitle(driver, "My Account");
        return myAccountHeading.isDisplayed();
    }
}

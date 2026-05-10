package pageobjects;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import utils.Waiters;

public class SuccessfulRegistrationPage extends BasePage {

    @FindBy(css = "[href*='success']")
    private WebElement successText;

    public SuccessfulRegistrationPage(WebDriver driver) {
        super(driver);
    }

    public boolean isSuccessTextVisible() {
        Waiters.waitForPageTitle(driver, "Your Account Has Been Created!");
        return successText.isDisplayed();
    }
}

package pageobjects;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;

public class RegistrationPage extends BasePage {

    @FindBy(css = "#input-firstname")
    private WebElement firstnameInput;

    @FindBy(css = "#input-lastname")
    private WebElement lastnameInput;

    @FindBy(css = "#input-email")
    private WebElement emailInput;

    @FindBy(css = "#input-telephone")
    private WebElement telephoneInput;

    @FindBy(css = "#input-password")
    private WebElement passwordInput;

    @FindBy(css = "#input-confirm")
    private WebElement confirmPasswordInput;

    @FindBy(css = "input[name='agree']")
    private WebElement agreeCheckboxInput;

    @FindBy(css = "input[value='Continue']")
    private WebElement continueButton;

//    For fail
    @FindBy(css = ".alert.alert-danger.alert-dismissible")
    private WebElement emptyCheckboxWarning;

    public RegistrationPage(WebDriver driver) {
        super(driver);
    }

    public void typeFirstName(String firstName) {
        firstnameInput.sendKeys(firstName);
    }

    public void typeLastName(String lastName) {
        lastnameInput.sendKeys(lastName);
    }

    public void typeEmail(String email) {
        emailInput.sendKeys(email);
    }

    public void typeTelephone(String telephone) {
        telephoneInput.sendKeys(telephone);
    }

    public void typePassword(String password) {
        passwordInput.sendKeys(password);
    }

    public void typeConfirmPassword(String confirmPassword) {
        confirmPasswordInput.sendKeys(confirmPassword);
    }

    public void clickAgreeCheckbox() {
        agreeCheckboxInput.click();
    }

    public void clickContinueButton() {
        continueButton.click();
    }

//    Galima perkelti į BasePage!
    public boolean isWarningVisible() {
        return emptyCheckboxWarning.isDisplayed();
    }



}

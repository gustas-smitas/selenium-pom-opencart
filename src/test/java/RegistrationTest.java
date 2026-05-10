import net.bytebuddy.utility.RandomString;
import net.datafaker.Faker;
import org.junit.jupiter.api.Test;
import pageobjects.HomePage;
import pageobjects.RegistrationPage;
import pageobjects.SuccessfulRegistrationPage;
import static org.assertj.core.api.Assertions.assertThat;
import static utils.Fakers.createFakeEmail;

class RegistrationTest extends BaseTest {
    HomePage homePage;
    RegistrationPage registrationPage;
    SuccessfulRegistrationPage successfulRegistrationPage;


    @Test
    void registrationTest() {
        homePage = new HomePage(driver);
        registrationPage = new RegistrationPage(driver);
        successfulRegistrationPage = new SuccessfulRegistrationPage(driver);

        homePage.clickMyAccountLink();
        homePage.clickRegistrationLink();

        registrationPage.typeFirstName("name");
        registrationPage.typeLastName("lastname");

        registrationPage.typeEmail(createFakeEmail());
        registrationPage.typeTelephone("+37060012345");

        registrationPage.typePassword("password");
        registrationPage.typeConfirmPassword("password");

        registrationPage.clickAgreeCheckbox();

        registrationPage.clickContinueButton();

        assertThat(successfulRegistrationPage.isSuccessTextVisible()).isTrue();
    }

    @Test
    void emptyPolicyCheckbox_failedRegistrationTest() {
        homePage = new HomePage(driver);
        registrationPage = new RegistrationPage(driver);

        homePage.clickMyAccountLink();
        homePage.clickRegistrationLink();

        registrationPage.typeFirstName("name");
        registrationPage.typeLastName("lastname");

        registrationPage.typeEmail(createFakeEmail());
        registrationPage.typeTelephone("+37060012345");

        registrationPage.typePassword("password");
        registrationPage.typeConfirmPassword("password");

        registrationPage.clickContinueButton();

        assertThat(registrationPage.isWarningVisible()).isTrue();
    }


}

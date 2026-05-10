import org.junit.jupiter.api.Test;
import pageobjects.AccountPage;
import pageobjects.HomePage;
import pageobjects.LoginPage;

import static org.assertj.core.api.Assertions.assertThat;


class LoginTest extends BaseTest {
    HomePage homePage;
    LoginPage loginPage;
    AccountPage accountPage;

    @Test
    void loginTest() {
        homePage = new HomePage(driver);
        loginPage = new LoginPage(driver);
        accountPage = new AccountPage(driver);

        homePage.clickMyAccountLink();
        homePage.clickLoginLink();
        loginPage.typeEmail("email2305@gmail.com");

//        type pass
        loginPage.typePassword("password2305");

//        click login
        loginPage.clickLoginButton();

//        ASERT (new page!)
        assertThat(accountPage.isHeadingVisible()).isTrue();
    }

    @Test
    void negativeLoginTest() {
        homePage = new HomePage(driver);
        loginPage = new LoginPage(driver);

        homePage.clickMyAccountLink();
        homePage.clickLoginLink();
        loginPage.typeEmail("email2305false@gmail.com");

//        type pass
        loginPage.typePassword("password2305false");

//        click login
        loginPage.clickLoginButton();

//        ASERT (new page!)
        assertThat(loginPage.isAlertVisible()).isTrue();
    }
}



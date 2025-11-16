package saucedemo.tests;

import org.hamcrest.MatcherAssert;
import org.hamcrest.Matchers;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.ValueSource;
import saucedemo.data.Constants;
import saucedemo.driver.DriverFactory;
import saucedemo.pages.LoginPage;
import saucedemo.pages.ProductsPage;

import java.util.Objects;

public class LoginTest extends BaseTest {

    @ParameterizedTest
    @ValueSource(strings = {"firefox", "edge"})
    void UC1_emptyCredentials(String browser) {
        driver = DriverFactory.createDriver(browser);
        LoginPage login = new LoginPage(driver);

        login.open();
        login.enterUsername(Constants.RANDOM_USERNAME);
        login.enterPassword(Constants.RANDOM_PASSWORD);
        login.clearUsername();
        login.clearPassword();
        login.clickLogin();

        MatcherAssert.assertThat(login.getErrorMessage(), Matchers.containsString(Constants.USERNAME_REQUIRED_ERRORMSG));
    }

    @ParameterizedTest
    @ValueSource(strings = {"firefox", "edge"})
    void UC2_missingPassword(String browser) {
        driver = DriverFactory.createDriver(browser);
        LoginPage login = new LoginPage(driver);

        login.open();
        login.enterUsername(Constants.RANDOM_USERNAME);
        login.enterPassword(Constants.RANDOM_PASSWORD);
        login.clearPassword();
        login.clickLogin();

        MatcherAssert.assertThat(login.getErrorMessage(), Matchers.containsString(Constants.PASSWORD_REQUIRED_ERRORMSG));
    }

    @ParameterizedTest
    @ValueSource(strings = {"firefox", "edge"})
    void UC3_validCredentials(String browser) {

        driver = DriverFactory.createDriver(browser);
        LoginPage login = new LoginPage(driver);
        ProductsPage product = new ProductsPage(driver);

        login.open();
        login.enterUsername(Constants.VALID_USERNAME);
        login.enterPassword(Constants.VALID_PASSWORD);
        login.clickLogin();

        MatcherAssert.assertThat(Objects.requireNonNull(driver.getTitle()), Matchers.equalTo(Constants.EXPECTED_TITLE));
        MatcherAssert.assertThat(product.getDashboardText(), Matchers.equalTo(Constants.EXPECTED_TITLE));
    }
}
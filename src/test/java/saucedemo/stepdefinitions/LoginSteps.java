package saucedemo.stepdefinitions;

import io.cucumber.java.After;
import io.cucumber.java.Before;
import io.cucumber.java.en.Given;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;
import org.hamcrest.MatcherAssert;
import org.hamcrest.Matchers;
import org.openqa.selenium.WebDriver;
import org.slf4j.Logger;
import saucedemo.data.Constants;
import saucedemo.driver.BrowserFactory;
import saucedemo.driver.BrowserStrategy;
import saucedemo.pages.LoginPage;
import saucedemo.pages.ProductsPage;
import saucedemo.util.LoggingUtil;

public class LoginSteps {

    private WebDriver driver;
    private LoginPage loginPage;
    private ProductsPage productsPage;
    private static final Logger log = LoggingUtil.getLogger(LoginSteps.class);


    @Before
    public void setup() {
        String browser = System.getProperty("browser", "firefox");
        BrowserStrategy strategy = BrowserFactory.getStrategy(browser);

        driver = strategy.createDriver();
        loginPage = new LoginPage(driver);
        productsPage = new ProductsPage(driver);

        log.info("running on " + browser + " | Thread: " + Thread.currentThread());
    }

    @After
    public void tearDown() {
        if (driver != null) {
            driver.quit();
        }
    }

    @Given("I am on the login page")
    public void i_am_on_the_login_page() {
        loginPage.open();
    }

    @When("I type username {string}")
    public void i_type_username(String username) {
        loginPage.enterUsername(username);
    }

    @When("I type password {string}")
    public void i_type_password(String password) {
        loginPage.enterPassword(password);
    }

    @When("I clear both fields")
    public void i_clear_both_fields() {
        loginPage.clearUsername();
        loginPage.clearPassword();
    }

    @When("I clear the password field")
    public void i_clear_password_field() {
        loginPage.clearPassword();
    }

    @When("I click Login")
    public void i_click_login() {
        loginPage.clickLogin();
    }

    @Then("I should see error {string}")
    public void i_should_see_error(String expectedError) {
        MatcherAssert.assertThat(loginPage.getErrorMessage(), Matchers.containsString(expectedError));
    }

    @Then("I should be on the products page")
    public void i_should_be_on_the_products_page() {
        MatcherAssert.assertThat(productsPage.getDashboardText(), Matchers.equalTo(Constants.EXPECTED_TITLE));
    }
}
package saucedemo.pages;

import org.openqa.selenium.By;
import org.openqa.selenium.Keys;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;
import saucedemo.data.Constants;

public class LoginPage extends BasePage {

    private final By usernameField = By.xpath("//input[@id='user-name']");
    private final By passwordField = By.xpath("//input[@id='password']");
    private final By loginButton = By.xpath("//input[@id='login-button']");
    private final By errorMessage = By.xpath("//h3[@data-test='error']");


    public LoginPage(WebDriver driver) {
        super(driver);
    }

    public void open() {
        driver.get(Constants.BASE_URL);
    }

    public void enterUsername(String username) {
        WebElement nameField = wait.until(ExpectedConditions.visibilityOfElementLocated(usernameField));
        nameField.clear();
        nameField.sendKeys(username);
    }

    public void clearUsername() {
        WebElement field = wait.until(ExpectedConditions.visibilityOfElementLocated(usernameField));
        field.sendKeys(Keys.chord(Keys.CONTROL, "a"), Keys.BACK_SPACE);
    }


    public void enterPassword(String password) {
        WebElement passField = wait.until(ExpectedConditions.visibilityOfElementLocated(passwordField));
        passField.clear();
        passField.sendKeys(password);
    }

    public void clearPassword() {
        WebElement field = wait.until(ExpectedConditions.visibilityOfElementLocated(passwordField));
        field.sendKeys(Keys.chord(Keys.CONTROL, "a"), Keys.BACK_SPACE);
    }

    public void clickLogin() {
        wait.until(ExpectedConditions.visibilityOfElementLocated(loginButton)).click();
    }

    public String getErrorMessage() {
        return wait.until(ExpectedConditions.visibilityOfElementLocated(errorMessage)).getText();
    }

}
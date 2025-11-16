package saucedemo.driver;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.firefox.FirefoxDriver;
import org.openqa.selenium.firefox.FirefoxOptions;

public class FireFoxStrategy implements BrowserStrategy {

    @Override
    public WebDriver createDriver() {
        return new FirefoxDriver(new FirefoxOptions());
    }
}
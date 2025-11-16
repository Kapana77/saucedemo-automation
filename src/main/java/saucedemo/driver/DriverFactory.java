package saucedemo.driver;

import org.openqa.selenium.WebDriver;

public class DriverFactory {

    public static WebDriver createDriver(String browserName) {

        BrowserStrategy strategy = BrowserFactory.getStrategy(browserName);

        return strategy.createDriver();
    }
}
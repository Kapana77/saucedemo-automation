package saucedemo.driver;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.edge.EdgeDriver;
import org.openqa.selenium.edge.EdgeOptions;

public class EdgeStrategy implements BrowserStrategy {

    @Override
    public WebDriver createDriver() {
        return new EdgeDriver(new EdgeOptions());
    }
}
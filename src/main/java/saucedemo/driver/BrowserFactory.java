package saucedemo.driver;

public class BrowserFactory {

    public static BrowserStrategy getStrategy(String browserName) {

        if (browserName == null) browserName = "edge";

        switch (browserName.toLowerCase()) {
            case "firefox":
                return new FireFoxStrategy();
            default:
                return new EdgeStrategy();

        }
    }
}
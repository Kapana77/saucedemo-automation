package saucedemo.tests;

import org.junit.jupiter.api.AfterEach;
import org.openqa.selenium.WebDriver;
import org.slf4j.Logger;
import saucedemo.util.LoggingUtil;

public abstract class BaseTest {

    protected WebDriver driver;
    private static final Logger log = LoggingUtil.getLogger(BaseTest.class);

    @AfterEach
    void tearDown() {
        if (driver != null) {
            log.info("tearing down");
            driver.quit();
        }
    }
}
package saucedemo.runners;

import io.cucumber.junit.CucumberOptions;
import io.cucumber.junit.Cucumber;
import org.junit.runner.RunWith;

@RunWith(Cucumber.class)
@CucumberOptions(
        features = "src/test/resources/features",
        glue = "saucedemo.stepdefinitions",
        plugin = {
                "pretty",
                "html:target/cucumber-report.html"},
        monochrome = true)

public class CucumberTestRunner {
}
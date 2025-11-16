package saucedemo.pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;

public class ProductsPage extends BasePage {
    private final By dashBoardText = By.xpath("//div[@class='app_logo']");
    public ProductsPage(WebDriver driver) {
        super(driver);
    }

    public String getDashboardText() {
        WebElement dashBoard = wait.until(ExpectedConditions.visibilityOfElementLocated(dashBoardText));
        return dashBoard.getText();
    }

}
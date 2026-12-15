package pages;

import io.qameta.allure.Step;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;

import java.util.ArrayList;
import java.util.List;

public class CartPage extends BasePage{
    private final By cartLink = By.className("shopping_cart_link");
    private final By title = By.className("title");
    private final By product = By.className("inventory_item_name");
    private final By checkoutButton = By.id("checkout");

    public CartPage(WebDriver driver) {
        super(driver);
    }
    @Step("Нажать на ссылку.")
    public void clickLink() {
        driver.findElement(cartLink).click();
    }

    public String getCurrentUrl() {
        return driver.getCurrentUrl();
    }

    public boolean pageTitleVisible() {
        return driver.findElement(title).isDisplayed();
    }

    public String getTitleText() {
        return driver.findElement(title).getText();
    }

    public boolean productVisible() {
        return driver.findElement(product).isDisplayed();
    }

    public String getProductName() {
        return driver.findElement(product).getText();
    }

    public ArrayList<String> getProductsName() {
        List<WebElement> allProducts = driver.findElements(product);
        ArrayList<String> names = new ArrayList<>();
        for(WebElement name : allProducts) {
          names.add(name.getText());
        }
        return names;
    }

    public String getColorButton() {
        return driver.findElement(checkoutButton).getCssValue("background-color");
    }

    public boolean buttonVisible() {
        return driver.findElement(checkoutButton).isDisplayed();
    }
}

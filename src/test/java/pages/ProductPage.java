package pages;

import io.qameta.allure.Step;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

public class ProductPage extends BasePage {
    private static final String ADD_TO_CART =
            "//*[text()='%s']//ancestor::div[@class='inventory_item']//child::button[text()='Add to cart']";
    private final By title = By.className("title");
    private final By elemCart = By.className("shopping_cart_badge");
    private final By buttonRemove = By.id("remove-sauce-labs-backpack");

    public ProductPage(WebDriver driver) {
        super(driver);
    }

    public boolean pageTitleVisible() {
        return driver.findElement(title).isDisplayed();
    }

    public String getTitleText() {
        return driver.findElement(title).getText();
    }

    public String getCurrentUrl() {
        return driver.getCurrentUrl();
    }

    public boolean productInCartVisible(){
        return driver.findElement(elemCart).isDisplayed();
    }

    public String getCartText() {return driver.findElement(elemCart).getText();}

    public String getButtonText() {return driver.findElement(buttonRemove).getText();}

    public String getColorButton() {
       return driver.findElement(buttonRemove).getCssValue("color");
    }

    @Step("Добавить товар в корзину.")
    public void addProductToCart(String productName) {
        driver.findElement(By.xpath(ADD_TO_CART.formatted(productName))).click();
    }
}

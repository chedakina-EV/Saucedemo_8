package tests;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import java.util.List;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertTrue;
import static user.UserFactory.standardUser;

public class CartTest extends BaseTest{
    List<String> productList =
            java.util.List.of("Sauce Labs Bike Light",
                    "Sauce Labs Fleece Jacket",
                    "Test.allTheThings() T-Shirt (Red)");

    @BeforeEach
    public void authorizationUser() {
        loginPage.open();
        loginPage.authorization(standardUser());
    }

    @Test
    @DisplayName("Проверка перехода на страницу Корзина")
    public void checkGoToCart() {
        productPage.addProductToCart("Sauce Labs Bike Light");
        cartPage.clickLink();

        assertTrue(cartPage.pageTitleVisible());
        assertEquals("Your Cart", cartPage.getTitleText());
        assertEquals("https://www.saucedemo.com/cart.html", cartPage.getCurrentUrl());
        assertTrue(cartPage.productVisible());
        assertEquals("Sauce Labs Backpack", cartPage.getProductName());
    }

    @Test
    @DisplayName("Провекра списка добавленых продуктов в корзину.")
    public void countProductsInCart() {
        for(String product : productList){
            productPage.addProductToCart(product);
        }
        cartPage.clickLink();

        assertEquals(cartPage.getProductsName(), productList);
    }

    @Test
    @DisplayName("Проверка цвета кнопки.")
    public void colorButtonCheckout() {
        productPage.addProductToCart("Sauce Labs Bike Light");
        cartPage.clickLink();

        assertTrue(cartPage.buttonVisible());
        assertEquals("rgba(61, 220, 145, 1)", cartPage.getColorButton());
    }
}

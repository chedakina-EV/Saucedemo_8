package tests;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import java.util.List;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertTrue;
import static user.UserFactory.standardUser;

public class ProductTest extends BaseTest{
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
    @DisplayName("Проверка на добавление продукта в корзину.")
    public void addingProductToCart(){
        productPage.addProductToCart("Sauce Labs Bike Light");

        assertTrue(productPage.productInCartVisible());
        assertEquals("1", productPage.getCartText());
        assertEquals("Remove",productPage.getButtonText());
        assertEquals("rgba(226, 35, 26, 1)", productPage.getColorButton());
    }

    @Test
    @DisplayName("Проверка на добавление 3 продуктов в корзину.")
    public void addingProductsToCart() {
        for(String product : productList){
            productPage.addProductToCart(product);
        }

        assertTrue(productPage.productInCartVisible());
        assertEquals("3", productPage.getCartText());
    }
}

package tests;

import enums.ProductName;
import io.qameta.allure.Epic;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import java.util.List;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertTrue;
import static user.UserFactory.standardUser;

@Epic("Страница товаров")
public class ProductTest extends BaseTest{
    List<String> productList =
            List.of(
                    ProductName.PRODUCT_1.getProductName(),
                    ProductName.PRODUCT_2.getProductName(),
                    ProductName.PRODUCT_3.getProductName()
            );

    @BeforeEach
    public void authorizationUser() {
        loginPage.open();
        loginPage.authorization(standardUser());
    }

    @Test
    @DisplayName("Проверка на добавление продукта в корзину.")
    public void addingProductToCart(){
        productPage.addProductToCart(ProductName.PRODUCT_1.getProductName());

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

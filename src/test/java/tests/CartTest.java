package tests;

import enums.PageUrl;
import enums.ProductName;
import enums.TitleName;
import io.qameta.allure.Epic;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import java.util.List;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertTrue;
import static user.UserFactory.standardUser;

@Epic("Корзина")
public class CartTest extends BaseTest{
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
    @DisplayName("Проверка перехода на страницу Корзина")
    public void checkGoToCart() {
        productPage.addProductToCart(ProductName.PRODUCT_1.getProductName());
        cartPage.clickLink();

        assertTrue(cartPage.pageTitleVisible());
        assertEquals(TitleName.TITLE_CART_PAGE.getTitle(), cartPage.getTitleText());
        assertEquals(PageUrl.CART_PAGE_URL.getPageUrl(), cartPage.getCurrentUrl());
        assertTrue(cartPage.productVisible());
        assertEquals(ProductName.PRODUCT_1.getProductName(), cartPage.getProductName());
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
        productPage.addProductToCart(ProductName.PRODUCT_1.getProductName());
        cartPage.clickLink();

        assertTrue(cartPage.buttonVisible());
        assertEquals("rgba(61, 220, 145, 1)", cartPage.getColorButton());
    }
}

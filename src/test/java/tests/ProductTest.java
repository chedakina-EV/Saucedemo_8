package tests;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertTrue;

public class ProductTest extends BaseTest{

    @BeforeEach
    public void authorizationUser() {
        loginPage.open();
        loginPage.authorization("standard_user", "secret_sauce");
    }

    @Test
    public void addingProductToCart(){
        productPage.clickElement();

        assertTrue(productPage.productInCartVisible());
        assertEquals("1", productPage.getCartText());
        assertEquals("Remove",productPage.getButtonText());
    }
}

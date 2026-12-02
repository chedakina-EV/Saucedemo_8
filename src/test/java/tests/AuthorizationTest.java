package tests;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.CsvSource;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertTrue;

public class AuthorizationTest extends BaseTest {

    @Test
    @DisplayName("Проверка с валидными данными.")
    public void validLoginPassword() {
        loginPage.open();
        loginPage.authorization("standard_user", "secret_sauce");

        assertTrue(productPage.pageTitleVisible());
        assertEquals("Products", productPage.getTitleText());
        assertEquals("https://www.saucedemo.com/inventory.html", productPage.getCurrentUrl());
    }

    @ParameterizedTest(name = "Проверка логин {0}, пароль {1}")
    @CsvSource({
            "locked_out_user, secret_sauce, 'Epic sadface: Sorry, this user has been locked out.'",
            "'', '', 'Epic sadface: Username is required'",
            "standard_user, '', 'Epic sadface: Password is required'",
            "standard_user, Secret_sauce, 'Epic sadface: Username and password do not match any user in this service'",
            "'', secret_sauce, 'Epic sadface: Username is required'",
            "Standard_user, secret_sauce, 'Epic sadface: Username and password do not match any user in this service'"
    })
    @DisplayName("Проверка с не валидными данными.")
    public void invalidLoginPassword(String username, String password, String errorExpected) {
        loginPage.open();
        loginPage.authorization(username, password);

        assertTrue(loginPage.errorMsgVisible());
        assertEquals(errorExpected, loginPage.errorMsgText());
    }
}

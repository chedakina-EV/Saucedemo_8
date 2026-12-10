package tests;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.Arguments;
import org.junit.jupiter.params.provider.MethodSource;
import user.User;
import user.UserFactory;

import java.util.stream.Stream;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertTrue;
import static user.UserFactory.standardUser;

public class AuthorizationTest extends BaseTest {

    @Test
    @DisplayName("Проверка с валидными данными.")
    public void validLoginPassword() {
        loginPage.open();
        loginPage.authorization(standardUser());

        assertTrue(productPage.pageTitleVisible());
        assertEquals("Products", productPage.getTitleText());
        assertEquals("https://www.saucedemo.com/inventory.html", productPage.getCurrentUrl());
    }

    @ParameterizedTest
    @MethodSource("provideDataUserPasswordMsg")
    @DisplayName("Проверка с не валидными данными.")
    public void invalidLoginPassword(User dynamicValue, String errorExpected) {
        loginPage.open();
        loginPage.authorization(dynamicValue);

        assertTrue(loginPage.errorMsgVisible());
        assertEquals(errorExpected, loginPage.errorMsgText());
    }

    private static Stream<Arguments> provideDataUserPasswordMsg() {
        return Stream.of(
                Arguments.of(
                        UserFactory.lockedUser(), "Epic sadface: Sorry, this user has been locked out."),
                Arguments.of(
                        UserFactory.emptyAll(), "Epic sadface: Username is required"),
                Arguments.of(
                        UserFactory.emptyPassword(), "Epic sadface: Password is required"),
                Arguments.of(
                        UserFactory.invalidPassword(),
                        "Epic sadface: Username and password do not match any user in this service"),
                Arguments.of(
                        UserFactory.emptyUser(), "Epic sadface: Username is required"),
                Arguments.of(
                        UserFactory.invalidUser(),
                        "Epic sadface: Username and password do not match any user in this service")
        );
    }
}

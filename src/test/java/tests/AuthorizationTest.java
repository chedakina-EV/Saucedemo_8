package tests;

import enums.ErrorMessage;
import enums.PageUrl;
import enums.TitleName;
import io.qameta.allure.Epic;
import org.assertj.core.api.SoftAssertions;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.Arguments;
import org.junit.jupiter.params.provider.MethodSource;
import user.User;
import user.UserFactory;

import java.util.stream.Stream;

import static user.UserFactory.standardUser;

@Epic("Форма авторизации.")
public class AuthorizationTest extends BaseTest {

    @Test
    @DisplayName("Проверка с валидными данными.")
    public void validLoginPassword() {
        SoftAssertions softly = new SoftAssertions();
        loginPage.open();
        loginPage.authorization(standardUser());

        softly.assertThat(productPage.pageTitleVisible()).isTrue();
        softly.assertThat(productPage.getTitleText()).isEqualTo(TitleName.TITLE_PRODUCT_PAGE.getTitle());
        softly.assertThat( productPage.getCurrentUrl()).isEqualTo(PageUrl.PRODUCT_PAGE_URL.getPageUrl());
        softly.assertAll();
    }

    @ParameterizedTest
    @MethodSource("provideDataUserPasswordMsg")
    @DisplayName("Проверка с не валидными данными.")
    public void invalidLoginPassword(User dynamicValue, String errorExpected) {
        SoftAssertions softly = new SoftAssertions();
        loginPage.open();
        loginPage.authorization(dynamicValue);

        softly.assertThat(loginPage.errorMsgVisible()).isTrue();
        softly.assertThat(loginPage.errorMsgText()).isEqualTo(errorExpected);
        softly.assertAll();
    }

    private static Stream<Arguments> provideDataUserPasswordMsg() {
        return Stream.of(
                Arguments.of(
                        UserFactory.lockedUser(), ErrorMessage.LOCKED_USER.getErrorText()),
                Arguments.of(
                        UserFactory.emptyAll(), ErrorMessage.EMPTY_USER.getErrorText()),
                Arguments.of(
                        UserFactory.emptyPassword(), ErrorMessage.EMPTY_PASSWORD.getErrorText()),
                Arguments.of(
                        UserFactory.invalidPassword(), ErrorMessage.INVALID_PASSWORD_USER.getErrorText()),
                Arguments.of(
                        UserFactory.emptyUser(), ErrorMessage.EMPTY_USER.getErrorText()),
                Arguments.of(
                        UserFactory.invalidUser(), ErrorMessage.INVALID_PASSWORD_USER.getErrorText())
        );
    }
}

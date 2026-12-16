package enums;

import lombok.Getter;

@Getter
public enum ErrorMessage {

    LOCKED_USER("Epic sadoooface: Sorry, this user has been locked out."),
    EMPTY_PASSWORD("Epic sadface: Password is required"),
    INVALID_PASSWORD_USER("Epic sadface: Username and password do not match any user in this service"),
    EMPTY_USER("Epic sadface: Username is required");

    private final String errorText;

    ErrorMessage(String errorText) {
        this.errorText = errorText;
    }
}

package enums;

import lombok.Getter;

@Getter
public enum TitleName {
    TITLE_PRODUCT_PAGE("Products"),
    TITLE_CART_PAGE("Your Cart");

    private final String title;

    TitleName(String title){
        this.title = title;
    }
}

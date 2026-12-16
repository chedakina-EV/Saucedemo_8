package enums;

import lombok.Getter;

@Getter
public enum PageUrl {
    PRODUCT_PAGE_URL("https://www.saucedemo.com/inventory.html"),
    CART_PAGE_URL("https://www.saucedemo.com/cart.html");

    private final String pageUrl;

    PageUrl(String pageUrl){
        this.pageUrl = pageUrl;
    }
}

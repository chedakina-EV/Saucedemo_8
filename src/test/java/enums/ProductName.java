package enums;

import lombok.Getter;

@Getter
public enum ProductName {
    PRODUCT_1("Sauce Labs Bike Light"),
    PRODUCT_2("Sauce Labs Fleece Jacket"),
    PRODUCT_3("Test.allTheThings() T-Shirt (Red)");

    private final String productName;

    ProductName(String productName) {
        this.productName = productName;
    }
}

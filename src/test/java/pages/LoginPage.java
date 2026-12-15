package pages;

import io.qameta.allure.Step;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import user.User;

public class LoginPage extends BasePage{
    private final By loginInput = By.id("user-name");
    private final By passwordInput = By.id("password");
    private final By loginButton = By.id("login-button");
    private final By errorMsg = By.cssSelector("h3[data-test='error']");

    public LoginPage(WebDriver driver) {
        super(driver);
    }

    @Step("Открыть страницу https://www.saucedemo.com/")
    public void open() {
        driver.get(BASE_URL);
    }

    @Step("Авторизоваться под = {user.user}, {user.password}")
    public void authorization(User user) {
        driver.findElement(loginInput).sendKeys(user.getUser());
        driver.findElement(passwordInput).sendKeys(user.getPassword());
        driver.findElement(loginButton).click();
    }

    public boolean errorMsgVisible() {
        return driver.findElement(errorMsg).isDisplayed();
    }

    public String errorMsgText() {
        return driver.findElement(errorMsg).getText();
    }
}

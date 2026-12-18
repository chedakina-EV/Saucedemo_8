package tests;

import lombok.Getter;
import org.assertj.core.api.SoftAssertions;
import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.extension.ExtendWith;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;
import pages.CartPage;
import pages.LoginPage;
import pages.ProductPage;
import utils.AllureScreenshotExtension;

import java.time.Duration;

@Getter
@ExtendWith(AllureScreenshotExtension.class)
public class BaseTest {
    private static final ThreadLocal<WebDriver> DRIVER = new ThreadLocal<>();
    LoginPage loginPage;
    ProductPage productPage;
    CartPage cartPage;
    SoftAssertions softly;


    @BeforeEach
    public void setUp() {
        ChromeOptions options = new ChromeOptions();
        options.addArguments("start-maximized");
        options.addArguments("guest");
        WebDriver driver = new ChromeDriver(options);
        DRIVER.set(driver);
        driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(4));
        loginPage = new LoginPage(driver);
        productPage = new ProductPage(driver);
        cartPage = new CartPage(driver);
        softly = new SoftAssertions();
    }

    public WebDriver getDriver() {
        return DRIVER.get();
    }

    @AfterEach
    public void tearDown() {
        WebDriver driver = DRIVER.get();

        if (driver != null){
            try {
                driver.quit();
            } finally {
                DRIVER.remove();
            }
        }
    }
}

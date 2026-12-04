package academy.support;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import java.time.Duration;

/**
 * Helpers for the practice store, used in the labs from M1.3 onwards so the login is not repeated
 * in every test. In Level 2 this is replaced by Page Objects.
 */
public final class Store {
    private Store() {}

    public static void logIn(WebDriver driver) {
        logIn(driver, "standard", "secret123");
    }

    public static void logIn(WebDriver driver, String username, String password) {
        driver.get(StoreServer.BASE_URL + "/");
        driver.findElement(By.name("username")).sendKeys(username);
        driver.findElement(By.name("password")).sendKeys(password);
        driver.findElement(By.cssSelector("button[type=submit]")).click();
        new WebDriverWait(driver, Duration.ofSeconds(5)).until(ExpectedConditions.urlContains("products"));
    }

    /** The product card (article) whose heading is exactly `name`. */
    public static By product(String name) {
        return By.xpath("//article[h2[normalize-space()='" + name + "']]");
    }
}

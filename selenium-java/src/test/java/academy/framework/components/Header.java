package academy.framework.components;

import java.time.Duration;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

/**
 * Reusable component: the header appears on every page with a session.
 * This file is already complete. Use it as an example of how a Page Object is written:
 * locators as {@code By} (so the test can wait on them) and actions as methods.
 */
public class Header {
    public enum Section {
        PRODUCTS("Products"), ORDERS("Orders"), REPORTS("Reports"), TOOLS("Tools");

        final String label;

        Section(String label) {
            this.label = label;
        }
    }

    /** The header is drawn by JavaScript, so every action waits for it. */
    public static final By ROOT = By.cssSelector("nav[aria-label='Main']");
    public final By cartCount = By.cssSelector("[data-testid='cart-count']");
    public final By currentUser = By.cssSelector("[data-testid='current-user']");

    private final WebDriverWait wait;

    public Header(WebDriver driver) {
        this.wait = new WebDriverWait(driver, Duration.ofSeconds(5));
    }

    public void goTo(Section section) {
        wait.until(ExpectedConditions.elementToBeClickable(
                By.xpath("//nav[@aria-label='Main']//a[normalize-space()='" + section.label + "']"))).click();
    }

    public void goToCart() {
        wait.until(ExpectedConditions.elementToBeClickable(
                By.xpath("//nav[@aria-label='Main']//a[starts-with(normalize-space(), 'Cart')]"))).click();
    }

    public void logOut() {
        wait.until(ExpectedConditions.elementToBeClickable(By.id("log-out"))).click();
    }
}

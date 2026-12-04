package academy.framework.pages;

import academy.framework.components.Header;
import academy.support.StoreServer;
import java.time.Duration;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.support.ui.WebDriverWait;

/**
 * Base class for every page. Already complete.
 * Each child page defines its {@code path()} and inherits open(), title() and the header.
 */
public abstract class BasePage {
    protected final WebDriver driver;
    protected final WebDriverWait wait;
    public final Header header;

    protected BasePage(WebDriver driver) {
        this.driver = driver;
        this.wait = new WebDriverWait(driver, Duration.ofSeconds(5));
        this.header = new Header(driver);
    }

    /** The page's path, for example "/cart.html". */
    public abstract String path();

    public void open() {
        driver.get(StoreServer.BASE_URL + path());
    }

    /** The page's main heading (h1). */
    public By title() {
        return By.tagName("h1");
    }
}

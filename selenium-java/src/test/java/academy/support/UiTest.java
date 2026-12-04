package academy.support;

import java.time.Duration;
import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.BeforeAll;
import org.junit.jupiter.api.BeforeEach;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;
import org.openqa.selenium.support.ui.WebDriverWait;

/**
 * Base class for the UI labs. Each test gets a new Chrome window in `driver`
 * and a WebDriverWait of 5 seconds in `wait`. It is closed after each test.
 *
 * Environment variables:
 *   HEADED=true      shows the browser (by default it runs headless)
 *   CHROME_BIN=...   path to a Chrome or Chromium binary, if it is not the system one
 *
 * Already complete: you do not need to change it. In Level 2 you build your own version.
 */
public abstract class UiTest {
    protected WebDriver driver;
    protected WebDriverWait wait;

    @BeforeAll
    static void startStore() {
        StoreServer.ensureRunning();
    }

    @BeforeEach
    void openBrowser() {
        ChromeOptions options = new ChromeOptions();
        if (!"true".equals(System.getenv("HEADED"))) options.addArguments("--headless=new");
        options.addArguments("--window-size=1280,900", "--no-sandbox", "--disable-dev-shm-usage");
        String binary = System.getenv("CHROME_BIN");
        if (binary != null && !binary.isBlank()) options.setBinary(binary);
        driver = new ChromeDriver(options);
        wait = new WebDriverWait(driver, Duration.ofSeconds(5));
    }

    @AfterEach
    void closeBrowser() {
        if (driver != null) driver.quit();
    }

    /** Opens a path of the practice store, for example open("/products.html"). */
    protected void open(String path) {
        driver.get(StoreServer.BASE_URL + path);
    }
}

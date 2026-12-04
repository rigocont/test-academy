package academy.level3.m3_2_configuration_and_environments;

import static org.openqa.selenium.support.ui.ExpectedConditions.textToBe;
import static org.openqa.selenium.support.ui.ExpectedConditions.urlContains;
import static org.openqa.selenium.support.ui.ExpectedConditions.visibilityOfElementLocated;

import academy.framework.support.Browser;
import academy.support.Store;
import academy.support.StoreServer;
import academy.support.UiTest;
import java.time.Duration;
import java.util.Map;
import org.junit.jupiter.api.BeforeAll;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Nested;
import org.junit.jupiter.api.Test;
import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.support.ui.WebDriverWait;

class SessionReuseLabTest extends UiTest {
    /** The localStorage of a session started through the UI. Filled ONCE per class. */
    static Map<String, String> standardSession;

    @BeforeAll
    @SuppressWarnings("unchecked")
    static void logInOnce() {
        // Already complete: logs in through the UI in a browser of its own and copies localStorage.
        StoreServer.ensureRunning();
        WebDriver setup = Browser.chrome();
        try {
            Store.logIn(setup);
            standardSession = (Map<String, String>) ((JavascriptExecutor) setup).executeScript(
                    "return Object.fromEntries(Object.entries(localStorage));");
        } finally {
            setup.quit();
        }
    }

    void restore(Map<String, String> session) {
        open("/health");
        JavascriptExecutor js = (JavascriptExecutor) driver;
        session.forEach((key, value) -> js.executeScript("localStorage.setItem(arguments[0], arguments[1]);", key, value));
    }

    @Nested
    class WithASession {
        @BeforeEach
        void useTheSavedSession() {
            restore(standardSession);
        }

        @Test
        void startsWithTheSessionOpen() {
            open("/products.html");
            wait.until(textToBe(By.cssSelector("[data-testid='current-user']"), "standard"));
        }

        @Test
        void theSessionIncludesTheApiToken() {
            open("/orders.html");
            wait.until(visibilityOfElementLocated(By.xpath("//table[@aria-label='Orders']/tbody/tr")));
        }
    }

    @Nested
    class WithoutASession {
        @Test
        void productsWithoutASessionGoesBackToTheLogin() {
            open("/products.html");
            wait.until(visibilityOfElementLocated(By.xpath("//h1[normalize-space()='Sign in']")));
        }
    }
}

package academy.level3.m3_2_configuration_and_environments;

import static academy.support.Unsolved.unsolved;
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

// M3.2 Reusable session (Selenium + Java track)
// Logging in through the UI in every test is slow. @BeforeAll below logs in ONCE and keeps the
// session's localStorage (username and token). Restore it so these tests start with a session.
// It is the Selenium version of Playwright's storageState.
//   mvn test -Dtest='academy/level3/m3_2_configuration_and_environments/SessionReuseLabTest'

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

    /**
     * TODO: localStorage belongs to an origin, so open a light page of the store first (/health),
     * then copy every entry of `session` with JavascriptExecutor (localStorage.setItem).
     */
    void restore(Map<String, String> session) {
        unsolved("restore the saved localStorage in this test's browser");
    }

    @Nested
    class WithASession {
        @BeforeEach
        void useTheSavedSession() {
            restore(standardSession);
        }

        @Test
        void startsWithTheSessionOpen() {
            unsolved("go straight to /products.html and check that the current user is \"standard\"");
        }

        @Test
        void theSessionIncludesTheApiToken() {
            unsolved("go to /orders.html and check that the orders table shows rows (the page needs the token)");
        }
    }

    @Nested
    class WithoutASession {
        // Nothing to do here: each test has a new browser, so without restore() there is no session.

        @Test
        void productsWithoutASessionGoesBackToTheLogin() {
            unsolved("go to /products.html and check that you end up on the login (\"Sign in\")");
        }
    }
}

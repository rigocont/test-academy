package academy.level1.m1_5_waits;

import static academy.support.Unsolved.unsolved;
import static org.junit.jupiter.api.Assertions.assertEquals;

import academy.support.Store;
import academy.support.UiTest;
import org.junit.jupiter.api.Test;
import org.openqa.selenium.By;

// M1.5 Waits (Selenium + Java track)
// Never Thread.sleep. Use explicit waits: wait.until(ExpectedConditions...) or your own condition
// as a lambda: wait.until(d -> ...). `wait` (5 s) comes from UiTest.
// Do not mix implicit and explicit waits: this project uses explicit waits only.
//   mvn test -Dtest='academy/level1/m1_5_waits/**'

class WaitsLabTest extends UiTest {

    @Test
    void theProductsLoadAfterASlowApiCall() {
        Store.logIn(driver);
        unsolved("check that \"Loading products...\" (id loading) disappears and that 6 articles appear, without fixed waits");
    }

    @Test
    void theSlowUserTakesAWhileToLogIn() {
        open("/");
        unsolved("log in by hand with \"slow\" / \"secret123\" and wait until the URL contains \"products\"");
    }

    @Test
    void flakyTestTheSalesReport() throws InterruptedException {
        Store.logIn(driver);
        driver.findElement(By.linkText("Reports")).click();
        driver.findElement(By.id("generate")).click();

        // The report takes between 1 and 3 seconds. This fixed wait passes sometimes and fails others.
        Thread.sleep(1500);
        assertEquals("Report ready", driver.findElement(By.id("status")).getText());

        unsolved("replace the two lines above with an explicit wait and run the test 5 times in a row");
    }

    @Test
    void writeYourOwnWaitCondition() {
        Store.logIn(driver);
        unsolved("reload the page and wait with wait.until(d -> ...) until there are exactly 6 articles; the lambda returns true when the condition is met");
    }
}

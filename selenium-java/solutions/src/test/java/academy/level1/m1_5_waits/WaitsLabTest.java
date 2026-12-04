package academy.level1.m1_5_waits;

import static org.junit.jupiter.api.Assertions.assertEquals;

import academy.support.Store;
import academy.support.UiTest;
import org.junit.jupiter.api.Test;
import org.openqa.selenium.By;
import org.openqa.selenium.support.ui.ExpectedConditions;

class WaitsLabTest extends UiTest {

    @Test
    void theProductsLoadAfterASlowApiCall() {
        Store.logIn(driver);
        wait.until(ExpectedConditions.invisibilityOfElementLocated(By.id("loading")));
        wait.until(ExpectedConditions.numberOfElementsToBe(By.tagName("article"), 6));
    }

    @Test
    void theSlowUserTakesAWhileToLogIn() {
        open("/");
        driver.findElement(By.name("username")).sendKeys("slow");
        driver.findElement(By.name("password")).sendKeys("secret123");
        driver.findElement(By.cssSelector("button[type=submit]")).click();
        wait.until(ExpectedConditions.urlContains("products"));
    }

    @Test
    void flakyTestTheSalesReport() {
        Store.logIn(driver);
        driver.findElement(By.linkText("Reports")).click();
        driver.findElement(By.id("generate")).click();
        wait.until(ExpectedConditions.textToBe(By.id("status"), "Report ready"));
        assertEquals("Report ready", driver.findElement(By.id("status")).getText());
    }

    @Test
    void writeYourOwnWaitCondition() {
        Store.logIn(driver);
        driver.navigate().refresh();
        wait.until(d -> d.findElements(By.tagName("article")).size() == 6);
    }
}

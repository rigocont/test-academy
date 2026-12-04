package academy.level2.m2_8_refactoring;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertTrue;

import academy.support.StoreServer;
import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.BeforeAll;
import org.junit.jupiter.api.Test;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;
import org.openqa.selenium.support.ui.Select;

// M2.8 Reading and refactoring someone else's code (Selenium + Java track)
// These tests PASS, but a team inherited them and nobody wants to maintain them.
// Your task: refactor them using the framework (StoreExtension and Page Objects) WITHOUT changing
// what they check. When you finish they must still pass.
//
// Before touching anything, write the list of "code smells" you find in your PR.
// Hints: names, duplication, magic data, fragile locators, Thread.sleep,
// tests that check many things, assertions that do not wait, a browser built by hand.
//   mvn test -Dtest='academy/level2/m2_8_refactoring/**'

class RefactoringLabTest {
    WebDriver d;

    @BeforeAll
    static void s() {
        StoreServer.ensureRunning();
    }

    @AfterEach
    void q() {
        d.quit();
    }

    @Test
    void test1() throws Exception {
        ChromeOptions o = new ChromeOptions();
        o.addArguments("--headless=new", "--window-size=1280,900", "--no-sandbox", "--disable-dev-shm-usage");
        if (System.getenv("CHROME_BIN") != null) o.setBinary(System.getenv("CHROME_BIN"));
        d = new ChromeDriver(o);
        d.get("http://localhost:" + System.getenv().getOrDefault("PORT", "3000") + "/");
        d.findElement(By.cssSelector("input[name=username]")).sendKeys("standard");
        d.findElement(By.cssSelector("input[name=password]")).sendKeys("secret123");
        d.findElement(By.cssSelector("button[type=submit]")).click();
        Thread.sleep(2000);
        d.findElement(By.cssSelector("ul li:nth-child(4) button")).click();
        d.findElement(By.cssSelector("ul li:nth-child(4) button")).click();
        d.findElement(By.cssSelector("ul li:nth-child(6) button")).click();
        assertEquals("3", d.findElement(By.cssSelector(".counter")).getText());
        d.findElement(By.cssSelector("header a:nth-child(5)")).click();
        Thread.sleep(1000);
        assertEquals(2, d.findElements(By.cssSelector("tbody tr")).size());
        assertEquals("$597 MXN", d.findElement(By.cssSelector("[data-testid=total]")).getText());
        d.findElement(By.cssSelector("#checkout-link")).click();
        Thread.sleep(1000);
        d.findElement(By.cssSelector("input[name=firstName]")).sendKeys("Ana");
        d.findElement(By.cssSelector("input[name=lastName]")).sendKeys("López");
        d.findElement(By.cssSelector("input[name=zip]")).sendKeys("123");
        d.findElement(By.cssSelector("button[type=submit]")).click();
        assertEquals("Zip code must have 5 digits", d.findElement(By.cssSelector("#error")).getText());
        d.findElement(By.cssSelector("input[name=zip]")).clear();
        d.findElement(By.cssSelector("input[name=zip]")).sendKeys("06600");
        d.findElement(By.cssSelector("button[type=submit]")).click();
        Thread.sleep(500);
        assertTrue(d.findElement(By.cssSelector("#confirmation")).isDisplayed());
    }

    @Test
    void test2() throws Exception {
        ChromeOptions o = new ChromeOptions();
        o.addArguments("--headless=new", "--window-size=1280,900", "--no-sandbox", "--disable-dev-shm-usage");
        if (System.getenv("CHROME_BIN") != null) o.setBinary(System.getenv("CHROME_BIN"));
        d = new ChromeDriver(o);
        d.get("http://localhost:" + System.getenv().getOrDefault("PORT", "3000") + "/");
        d.findElement(By.cssSelector("input[name=username]")).sendKeys("standard");
        d.findElement(By.cssSelector("input[name=password]")).sendKeys("secret123");
        d.findElement(By.cssSelector("button[type=submit]")).click();
        Thread.sleep(2000);
        new Select(d.findElement(By.cssSelector("#category"))).selectByValue("electronics");
        assertEquals(2, d.findElements(By.cssSelector("article")).size());
        d.findElement(By.cssSelector("#search")).sendKeys("xyz");
        assertTrue(d.findElement(By.cssSelector("#no-results")).isDisplayed());
    }
}

package academy.level1.m1_4_assertions;

import static org.junit.jupiter.api.Assertions.assertAll;
import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertFalse;

import academy.support.Store;
import academy.support.UiTest;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.openqa.selenium.By;
import org.openqa.selenium.support.ui.ExpectedConditions;

class AssertionsLabTest extends UiTest {
    private static final By CART_COUNT = By.cssSelector("[data-testid=cart-count]");
    private static final By TOTAL = By.cssSelector("[data-testid=total]");

    private void add(String name) {
        driver.findElement(Store.product(name)).findElement(By.tagName("button")).click();
    }

    private void goToCart() {
        driver.findElement(By.partialLinkText("Cart")).click();
        wait.until(ExpectedConditions.titleIs("QA Store | Cart"));
    }

    private void fillCart() {
        add("Thermal mug");
        add("Thermal mug");
        add("Notebook");
        goToCart();
    }

    @BeforeEach
    void logIn() {
        Store.logIn(driver);
        wait.until(ExpectedConditions.numberOfElementsToBe(By.tagName("article"), 6));
    }

    @Test
    void theCartCounterGoesUpWhenAdding() {
        add("Travel backpack");
        add("Notebook");
        wait.until(ExpectedConditions.textToBe(CART_COUNT, "2"));
        assertEquals("2", driver.findElement(CART_COUNT).getText());
    }

    @Test
    void theCartShowsOneRowPerProduct() {
        fillCart();
        wait.until(ExpectedConditions.numberOfElementsToBe(By.cssSelector("tbody tr"), 2));
        assertEquals(2, driver.findElements(By.cssSelector("tbody tr")).size());
    }

    @Test
    void theCartTotalIsCorrect() {
        fillCart();
        wait.until(ExpectedConditions.textToBe(TOTAL, "$597 MXN"));
        assertEquals("$597 MXN", driver.findElement(TOTAL).getText());
    }

    @Test
    void removingAProductUpdatesTheCart() {
        add("Travel backpack");
        goToCart();
        driver.findElement(By.xpath("//tbody//button[normalize-space()='Remove']")).click();
        wait.until(ExpectedConditions.visibilityOfElementLocated(By.id("empty")));
        assertEquals("Your cart is empty", driver.findElement(By.id("empty")).getText());
        assertFalse(driver.findElement(By.id("checkout-link")).isDisplayed());
    }

    @Test
    void groupedAssertionsCheckSeveralThingsEvenIfOneFails() {
        assertAll(
            () -> assertEquals("QA Store | Products", driver.getTitle()),
            () -> assertEquals("0", driver.findElement(CART_COUNT).getText()),
            () -> assertEquals(6, driver.findElements(By.tagName("article")).size()));
    }

    @Test
    void fixATestThatTestsNothing() {
        add("Travel backpack");
        wait.until(ExpectedConditions.textToBe(CART_COUNT, "1"));
        assertEquals("1", driver.findElement(CART_COUNT).getText());
    }
}

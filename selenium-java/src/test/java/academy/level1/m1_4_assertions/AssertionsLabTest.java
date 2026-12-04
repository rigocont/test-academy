package academy.level1.m1_4_assertions;

import static academy.support.Unsolved.unsolved;
import static org.junit.jupiter.api.Assertions.assertNotNull;

import academy.support.Store;
import academy.support.UiTest;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.openqa.selenium.By;
import org.openqa.selenium.support.ui.ExpectedConditions;

// M1.4 Assertions (Selenium + Java track)
// Selenium does not retry assertions for you: first WAIT for the state you expect
// (wait.until(ExpectedConditions.textToBe(...)), numberOfElementsToBe(...), invisibilityOf(...)),
// then assert with JUnit (assertEquals, assertTrue, assertAll...).
//   mvn test -Dtest='academy/level1/m1_4_assertions/**'

class AssertionsLabTest extends UiTest {
    private static final By CART_COUNT = By.cssSelector("[data-testid=cart-count]");

    /** Clicks the button of a product. No text match: after the first click it says "Added". */
    private void add(String name) {
        driver.findElement(Store.product(name)).findElement(By.tagName("button")).click();
    }

    @BeforeEach
    void logIn() {
        Store.logIn(driver);
        wait.until(ExpectedConditions.numberOfElementsToBe(By.tagName("article"), 6));
    }

    @Test
    void theCartCounterGoesUpWhenAdding() {
        unsolved("add 2 different products and check that the counter (data-testid cart-count) says \"2\"");
    }

    @Test
    void theCartShowsOneRowPerProduct() {
        unsolved("add Thermal mug twice and Notebook once, go to the cart (By.partialLinkText(\"Cart\")) and check that the table body has 2 rows");
    }

    @Test
    void theCartTotalIsCorrect() {
        // Tip: move the "add the products and go to the cart" steps to a helper and reuse it.
        unsolved("with the same products, check that the total (data-testid total) says \"$597 MXN\"");
    }

    @Test
    void removingAProductUpdatesTheCart() {
        unsolved("add 1 product, remove it in the cart and check \"Your cart is empty\" (id empty) and that Checkout (id checkout-link) is not displayed");
    }

    @Test
    void groupedAssertionsCheckSeveralThingsEvenIfOneFails() {
        // JUnit's assertAll runs every check and reports all the failures together.
        unsolved("on the products page check with assertAll the title \"QA Store | Products\", the counter at \"0\" and that there are 6 articles");
    }

    @Test
    void fixATestThatTestsNothing() {
        add("Travel backpack");
        // This test always passes: findElement never returns null, so it checks nothing.
        // Fix it so it fails if the counter is not "1".
        assertNotNull(driver.findElement(CART_COUNT));
        unsolved("delete this line when you fix the assertion above");
    }
}

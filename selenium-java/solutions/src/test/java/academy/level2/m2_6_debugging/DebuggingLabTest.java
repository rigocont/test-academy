package academy.level2.m2_6_debugging;

import static org.openqa.selenium.support.ui.ExpectedConditions.alertIsPresent;
import static org.openqa.selenium.support.ui.ExpectedConditions.elementToBeClickable;
import static org.openqa.selenium.support.ui.ExpectedConditions.frameToBeAvailableAndSwitchToIt;
import static org.openqa.selenium.support.ui.ExpectedConditions.textToBe;
import static org.openqa.selenium.support.ui.ExpectedConditions.textToBePresentInElementLocated;

import academy.framework.StoreExtension;
import academy.framework.components.Header.Section;
import academy.framework.pages.CartPage;
import academy.framework.pages.ProductsPage;
import academy.support.StoreServer;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.support.ui.WebDriverWait;

// Causes:
// 1. IndexOutOfBoundsException: "Index 0 out of bounds for length 0". findElements does NOT wait:
//    it ran while the products were still loading and returned an empty list. Synchronization.
//    Wait for the button of a specific product to be clickable.
// 2. TimeoutException: "expected text ('$498') ... but was ('$498 MXN')". The test assumed the
//    wrong format: the total includes the currency. Test error.
// 3. StaleElementReferenceException: filtering redraws the list, so the card found before no longer
//    exists in the page. Find the element again AFTER the action that redraws it. Synchronization.
// 4. UnhandledAlertException: the confirm was left open and the next command closed it (dismissed it),
//    so the cart was kept. The dialog must be accepted. Test error.
// 5. NoSuchElementException: the form is inside an iframe. Switch to the frame first. Test error.

@ExtendWith(StoreExtension.class)
class DebuggingLabTest {

    @Test
    void test1AddAProductToTheCart(WebDriver driver, WebDriverWait wait) {
        driver.get(StoreServer.BASE_URL + "/");
        driver.findElement(By.name("username")).sendKeys("standard");
        driver.findElement(By.name("password")).sendKeys("secret123");
        driver.findElement(By.cssSelector("button[type='submit']")).click();
        wait.until(elementToBeClickable(By.xpath("//article[h2[normalize-space()='Thermal mug']]//button"))).click();
        wait.until(textToBe(By.cssSelector("[data-testid='cart-count']"), "1"));
    }

    @Test
    void test2TheTotalOfTwoMugs(ProductsPage productsPage, CartPage cartPage, WebDriverWait wait) {
        productsPage.add("Thermal mug", "Thermal mug");
        productsPage.header.goToCart();
        wait.until(textToBe(cartPage.total(), "$498 MXN"));
    }

    @Test
    void test3AddAMugAfterFiltering(ProductsPage productsPage, WebDriver driver, WebDriverWait wait) {
        productsPage.filterByCategory("Home");
        driver.findElement(productsPage.card("Thermal mug")).findElement(By.tagName("button")).click();
        wait.until(textToBe(productsPage.header.cartCount, "1"));
    }

    @Test
    void test4EmptyTheCartFromTools(ProductsPage productsPage, WebDriver driver, WebDriverWait wait) {
        productsPage.add("Notebook");
        productsPage.header.goTo(Section.TOOLS);
        driver.findElement(By.id("confirm")).click();
        wait.until(alertIsPresent()).accept();
        wait.until(textToBe(By.id("dialog-result"), "Cart emptied"));
        wait.until(textToBe(productsPage.header.cartCount, "0"));
    }

    @Test
    void test5SendAQuestionToSupport(ProductsPage productsPage, WebDriver driver, WebDriverWait wait) {
        productsPage.header.goTo(Section.TOOLS);
        wait.until(frameToBeAvailableAndSwitchToIt(By.cssSelector("iframe[title='Support']")));
        driver.findElement(By.name("question")).sendKeys("My order has not arrived");
        driver.findElement(By.xpath("//button[text()='Send question']")).click();
        wait.until(textToBePresentInElementLocated(By.id("response"), "We received your question"));
    }
}

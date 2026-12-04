package academy.level2.m2_6_debugging;

import static org.openqa.selenium.support.ui.ExpectedConditions.textToBe;
import static org.openqa.selenium.support.ui.ExpectedConditions.visibilityOfElementLocated;

import academy.framework.StoreExtension;
import academy.framework.components.Header.Section;
import academy.framework.pages.CartPage;
import academy.framework.pages.ProductsPage;
import academy.support.StoreServer;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.WebDriverWait;

// M2.6 Exceptions and debugging (Selenium + Java track)
// The 5 tests in this file FAIL and each one has a different error.
// Do not fix them by eye: find the cause with the tools and write it in your PR.
//
//   mvn test -Dtest='academy/level2/m2_6_debugging/**'              → read each one's exception
//   HEADED=true mvn test -Dtest='academy/level2/m2_6_debugging/**'  → watch the browser
//   In your IDE: a breakpoint on the failing line and "Debug test" → step by step,
//   and evaluate driver.getPageSource() or driver.findElements(...) while it is paused.
//
// For each test write down: the exception (its class and message), what you saw, the cause,
// and classify it: test error, data, synchronization or app bug?

@ExtendWith(StoreExtension.class)
class DebuggingLabTest {

    @Test
    void test1AddAProductToTheCart(WebDriver driver, WebDriverWait wait) {
        driver.get(StoreServer.BASE_URL + "/");
        driver.findElement(By.name("username")).sendKeys("standard");
        driver.findElement(By.name("password")).sendKeys("secret123");
        driver.findElement(By.cssSelector("button[type='submit']")).click();
        driver.findElements(By.xpath("//button[text()='Add to cart']")).get(0).click();
        wait.until(textToBe(By.cssSelector("[data-testid='cart-count']"), "1"));
    }

    @Test
    void test2TheTotalOfTwoMugs(ProductsPage productsPage, CartPage cartPage, WebDriverWait wait) {
        productsPage.add("Thermal mug", "Thermal mug");
        productsPage.header.goToCart();
        wait.until(textToBe(cartPage.total(), "$498"));
    }

    @Test
    void test3AddAMugAfterFiltering(ProductsPage productsPage, WebDriver driver, WebDriverWait wait) {
        WebElement mug = driver.findElement(productsPage.card("Thermal mug"));
        productsPage.filterByCategory("Home");
        mug.findElement(By.tagName("button")).click();
        wait.until(textToBe(productsPage.header.cartCount, "1"));
    }

    @Test
    void test4EmptyTheCartFromTools(ProductsPage productsPage, WebDriver driver, WebDriverWait wait) {
        productsPage.add("Notebook");
        productsPage.header.goTo(Section.TOOLS);
        driver.findElement(By.id("confirm")).click();
        wait.until(textToBe(By.id("dialog-result"), "Cart emptied"));
        wait.until(textToBe(productsPage.header.cartCount, "0"));
    }

    @Test
    void test5SendAQuestionToSupport(ProductsPage productsPage, WebDriver driver, WebDriverWait wait) {
        productsPage.header.goTo(Section.TOOLS);
        driver.findElement(By.name("question")).sendKeys("My order has not arrived");
        driver.findElement(By.xpath("//button[text()='Send question']")).click();
        wait.until(visibilityOfElementLocated(By.id("response")));
    }
}

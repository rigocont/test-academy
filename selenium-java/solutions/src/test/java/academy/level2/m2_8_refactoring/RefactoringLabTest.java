package academy.level2.m2_8_refactoring;

import static org.openqa.selenium.support.ui.ExpectedConditions.numberOfElementsToBe;
import static org.openqa.selenium.support.ui.ExpectedConditions.textToBe;
import static org.openqa.selenium.support.ui.ExpectedConditions.visibilityOfElementLocated;

import academy.framework.StoreExtension;
import academy.framework.pages.CartPage;
import academy.framework.pages.CheckoutPage;
import academy.framework.pages.CheckoutPage.ShippingData;
import academy.framework.pages.ProductsPage;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Nested;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.openqa.selenium.By;
import org.openqa.selenium.support.ui.WebDriverWait;

// Code smells in the original and how they were solved:
// - Names "test1"/"test2", "d", "o", "s", "q": they say nothing → names that describe the behavior.
// - One giant test that checks cart, total and checkout → independent tests grouped with @Nested.
// - Browser options and login copied into every test → StoreExtension and the productsPage fixture.
// - Hand-built URL → StoreServer.BASE_URL, used by the Page Objects.
// - Thread.sleep → explicit waits (WebDriverWait) and the fixture's waitForLoad().
// - nth-child and structural CSS selectors → Page Objects with locators by name and text.
// - assertEquals(x, element.getText()) checks only once → wait.until(textToBe(...)), which retries.
// - Magic data ("ul li:nth-child(4)" was the mug) → explicit product names.
// - "throws Exception" hid the sleeps' InterruptedException → no longer needed.

@ExtendWith(StoreExtension.class)
class RefactoringLabTest {

    @Nested
    class Cart {
        @Test
        void addingProductsIncreasesTheCounter(ProductsPage productsPage, WebDriverWait wait) {
            productsPage.add("Thermal mug", "Thermal mug", "Notebook");
            wait.until(textToBe(productsPage.header.cartCount, "3"));
        }

        @Test
        void groupsByProductAndCalculatesTheTotal(ProductsPage productsPage, CartPage cartPage, WebDriverWait wait) {
            productsPage.add("Thermal mug", "Thermal mug", "Notebook");
            productsPage.header.goToCart();
            wait.until(numberOfElementsToBe(cartPage.rows(), 2));
            wait.until(textToBe(cartPage.total(), "$597 MXN"));
        }
    }

    @Nested
    class Checkout {
        @BeforeEach
        void goToCheckout(ProductsPage productsPage, CartPage cartPage) {
            productsPage.add("Thermal mug");
            productsPage.header.goToCart();
            cartPage.checkout();
        }

        @Test
        void aThreeDigitZipCodeShowsAnError(CheckoutPage checkoutPage, WebDriverWait wait) {
            checkoutPage.placeOrder(new ShippingData("Ana", "López", "123"));
            wait.until(textToBe(checkoutPage.error(), "Zip code must have 5 digits"));
        }

        @Test
        void withValidDataConfirmsTheOrder(CheckoutPage checkoutPage, WebDriverWait wait) {
            checkoutPage.placeOrder(new ShippingData("Ana", "López", "06600"));
            wait.until(visibilityOfElementLocated(checkoutPage.confirmation()));
        }
    }

    @Nested
    class Catalog {
        @Test
        void filteringByElectronicsShowsTwoProducts(ProductsPage productsPage, WebDriverWait wait) {
            productsPage.filterByCategory("Electronics");
            wait.until(numberOfElementsToBe(productsPage.cards(), 2));
        }

        @Test
        void aSearchWithNoMatchesShowsTheMessage(ProductsPage productsPage, WebDriverWait wait) {
            productsPage.search("xyz");
            wait.until(visibilityOfElementLocated(By.id("no-results")));
        }
    }
}

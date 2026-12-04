package academy.level2.m2_2_page_object_model;

import static org.openqa.selenium.support.ui.ExpectedConditions.numberOfElementsToBe;
import static org.openqa.selenium.support.ui.ExpectedConditions.textMatches;
import static org.openqa.selenium.support.ui.ExpectedConditions.textToBe;
import static org.openqa.selenium.support.ui.ExpectedConditions.textToBePresentInElementLocated;
import static org.openqa.selenium.support.ui.ExpectedConditions.visibilityOfElementLocated;

import academy.framework.pages.CartPage;
import academy.framework.pages.CheckoutPage;
import academy.framework.pages.CheckoutPage.ShippingData;
import academy.framework.pages.LoginPage;
import academy.framework.pages.ProductsPage;
import academy.support.UiTest;
import java.util.regex.Pattern;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Nested;
import org.junit.jupiter.api.Test;

// M2.2 Page Object Model (Selenium + Java track)
// These tests ARE ALREADY WRITTEN. Your job is to complete the Page Objects in
// src/test/java/academy/framework/pages/ (LoginPage, ProductsPage, CartPage, CheckoutPage)
// until all of them pass. Notice what you gain: the tests do not have a single locator.
//   mvn test -Dtest='academy/level2/m2_2_page_object_model/**'

class PageObjectLabTest extends UiTest {

    @Nested
    class Login {
        @Test
        void lockedUserSeesTheError() {
            LoginPage login = new LoginPage(driver);
            login.open();
            login.logIn("locked");
            wait.until(textToBe(login.errorMessage(), "This user is locked"));
        }

        @Test
        void standardUserReachesProducts() {
            LoginPage login = new LoginPage(driver);
            login.open();
            login.logInAs("standard");
            wait.until(textToBe(login.header.currentUser, "standard"));
        }
    }

    @Nested
    class Purchase {
        @BeforeEach
        void logIn() {
            LoginPage login = new LoginPage(driver);
            login.open();
            login.logInAs("standard");
        }

        @Test
        void searchAndFilterProducts() {
            ProductsPage products = new ProductsPage(driver);
            products.waitForLoad();
            wait.until(numberOfElementsToBe(products.cards(), 6));
            products.filterByCategory("Home");
            wait.until(numberOfElementsToBe(products.cards(), 2));
            products.search("mug");
            wait.until(numberOfElementsToBe(products.cards(), 1));
            wait.until(visibilityOfElementLocated(products.card("Thermal mug")));
        }

        @Test
        void theCartAddsUpQuantitiesAndTotal() {
            ProductsPage products = new ProductsPage(driver);
            products.add("Thermal mug", "Thermal mug", "Notebook");
            wait.until(textToBe(products.header.cartCount, "3"));

            products.header.goToCart();
            CartPage cart = new CartPage(driver);
            wait.until(numberOfElementsToBe(cart.rows(), 2));
            wait.until(textToBePresentInElementLocated(cart.row("Thermal mug"), "2"));
            wait.until(textToBe(cart.total(), "$597 MXN"));

            cart.remove("Thermal mug");
            wait.until(numberOfElementsToBe(cart.rows(), 1));
            wait.until(textToBe(cart.total(), "$99 MXN"));
        }

        @Test
        void fullCheckout() {
            ProductsPage products = new ProductsPage(driver);
            products.add("Travel backpack");
            products.header.goToCart();
            new CartPage(driver).checkout();

            CheckoutPage checkout = new CheckoutPage(driver);
            checkout.placeOrder(new ShippingData("Ana", "López", "0660"));
            wait.until(textToBe(checkout.error(), "Zip code must have 5 digits"));
            checkout.placeOrder(ShippingData.zipOnly("06600"));
            wait.until(visibilityOfElementLocated(checkout.confirmation()));
            wait.until(textMatches(checkout.orderNumber(), Pattern.compile("^QA-\\d{6}$")));
        }

        @Test
        void emptyingTheCartShowsTheMessage() {
            ProductsPage products = new ProductsPage(driver);
            products.add("Notebook");
            products.header.goToCart();
            CartPage cart = new CartPage(driver);
            cart.remove("Notebook");
            wait.until(visibilityOfElementLocated(cart.emptyMessage()));
        }
    }
}

package academy.level2.m2_3_fixtures;

import static org.openqa.selenium.support.ui.ExpectedConditions.numberOfElementsToBe;
import static org.openqa.selenium.support.ui.ExpectedConditions.textToBe;
import static org.openqa.selenium.support.ui.ExpectedConditions.visibilityOfElementLocated;

import academy.framework.StoreExtension;
import academy.framework.UseUser;
import academy.framework.pages.CartPage;
import academy.framework.pages.CheckoutPage;
import academy.framework.pages.CheckoutPage.ShippingData;
import academy.framework.pages.LoginPage;
import academy.framework.pages.ProductsPage;
import org.junit.jupiter.api.Nested;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.openqa.selenium.support.ui.WebDriverWait;

// M2.3 Fixtures (Selenium + Java track: a JUnit 5 extension)
// The same tests as M2.2, but now they ask for the Page Objects as parameters.
// Compare: no `new`, no @BeforeEach, no login in every test, and no base class.
// Your job: complete productsPage, cartPage and checkoutPage in academy/framework/Fixtures.java.
// StoreExtension (already complete) calls them and closes the browser after each test.
//   mvn test -Dtest='academy/level2/m2_3_fixtures/**'

@ExtendWith(StoreExtension.class)
class FixturesLabTest {

    @Test
    void theCartAddsUpQuantitiesAndTotal(ProductsPage productsPage, CartPage cartPage, WebDriverWait wait) {
        productsPage.add("Thermal mug", "Thermal mug", "Notebook");
        productsPage.header.goToCart();
        wait.until(numberOfElementsToBe(cartPage.rows(), 2));
        wait.until(textToBe(cartPage.total(), "$597 MXN"));
    }

    @Test
    void fullCheckout(ProductsPage productsPage, CartPage cartPage, CheckoutPage checkoutPage, WebDriverWait wait) {
        productsPage.add("Travel backpack");
        productsPage.header.goToCart();
        cartPage.checkout();
        checkoutPage.placeOrder(new ShippingData("Ana", "López", "06600"));
        wait.until(visibilityOfElementLocated(checkoutPage.confirmation()));
    }

    @Test
    void theProductsPageArrivesAlreadyLoaded(ProductsPage productsPage, WebDriverWait wait) {
        // No waitForLoad() here: the fixture already did it.
        wait.until(numberOfElementsToBe(productsPage.cards(), 6));
    }

    @Nested
    @UseUser("admin") // the Java version of test.use({ user: 'admin' })
    class WithAnotherUser {
        @Test
        void adminCanAlsoBuy(ProductsPage productsPage, WebDriverWait wait) {
            wait.until(textToBe(productsPage.header.currentUser, "admin"));
        }
    }

    @Test
    void loginIsStillAvailableAsAFixture(LoginPage loginPage, WebDriverWait wait) {
        loginPage.logIn("nobody", "x");
        wait.until(textToBe(loginPage.errorMessage(), "Invalid username or password"));
    }
}

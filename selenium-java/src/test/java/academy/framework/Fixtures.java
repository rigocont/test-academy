package academy.framework;

import static academy.support.Unsolved.unsolved;

import academy.framework.clients.OrdersClient;
import academy.framework.pages.CartPage;
import academy.framework.pages.CheckoutPage;
import academy.framework.pages.LoginPage;
import academy.framework.pages.OrdersPage;
import academy.framework.pages.ProductsPage;
import org.openqa.selenium.WebDriver;

/**
 * What each fixture prepares before handing it to the test. {@link StoreExtension} calls these
 * methods; the browser and the token are already created for you.
 *
 * <p>loginPage and orders are complete examples. You complete productsPage, cartPage and
 * checkoutPage in M2.3, and ordersPage in M2.14.
 */
final class Fixtures {
    private Fixtures() {}

    /** Complete example: creates the Page Object, prepares it and returns it. */
    static LoginPage loginPage(WebDriver driver) {
        LoginPage loginPage = new LoginPage(driver);
        loginPage.open();
        return loginPage;
    }

    /** M2.3: logs in through the UI as `user` and returns the products page already loaded. */
    static ProductsPage productsPage(WebDriver driver, String user) {
        return unsolved("Fixtures.productsPage: log in with LoginPage.logInAs(user) and wait for the products to load");
    }

    /** M2.3: the cart Page Object (does not navigate). */
    static CartPage cartPage(WebDriver driver) {
        return unsolved("Fixtures.cartPage");
    }

    /** M2.3: the checkout Page Object (does not navigate). */
    static CheckoutPage checkoutPage(WebDriver driver) {
        return unsolved("Fixtures.checkoutPage");
    }

    /** Complete: an orders API client with the token already set. */
    static OrdersClient orders(String token) {
        return new OrdersClient(token);
    }

    /**
     * M2.14: session started WITHOUT going through the login screen, and the orders page open.
     * The store keeps the session in localStorage ("username" and "token"). localStorage belongs to
     * an origin, so first open any page of the store (for example /health), set both keys with
     * JavascriptExecutor, and then open the orders page.
     */
    static OrdersPage ordersPage(WebDriver driver, String user, String token) {
        return unsolved("Fixtures.ordersPage");
    }
}

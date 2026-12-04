package academy.framework;

import academy.framework.clients.OrdersClient;
import academy.framework.pages.CartPage;
import academy.framework.pages.CheckoutPage;
import academy.framework.pages.LoginPage;
import academy.framework.pages.OrdersPage;
import academy.framework.pages.ProductsPage;
import academy.support.StoreServer;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;

final class Fixtures {
    private Fixtures() {}

    static LoginPage loginPage(WebDriver driver) {
        LoginPage loginPage = new LoginPage(driver);
        loginPage.open();
        return loginPage;
    }

    static ProductsPage productsPage(WebDriver driver, String user) {
        loginPage(driver).logInAs(user);
        ProductsPage productsPage = new ProductsPage(driver);
        productsPage.waitForLoad();
        return productsPage;
    }

    static CartPage cartPage(WebDriver driver) {
        return new CartPage(driver);
    }

    static CheckoutPage checkoutPage(WebDriver driver) {
        return new CheckoutPage(driver);
    }

    static OrdersClient orders(String token) {
        return new OrdersClient(token);
    }

    static OrdersPage ordersPage(WebDriver driver, String user, String token) {
        // localStorage belongs to an origin: open a light page of the store first.
        driver.get(StoreServer.BASE_URL + "/health");
        ((JavascriptExecutor) driver).executeScript(
                "localStorage.setItem('username', arguments[0]); localStorage.setItem('token', arguments[1]);",
                user, token);
        OrdersPage ordersPage = new OrdersPage(driver);
        ordersPage.open();
        return ordersPage;
    }
}

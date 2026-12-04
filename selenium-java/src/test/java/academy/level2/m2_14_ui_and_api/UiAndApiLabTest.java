package academy.level2.m2_14_ui_and_api;

import static academy.framework.data.Generators.newOrder;
import static academy.framework.data.Generators.uniqueCustomer;
import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.openqa.selenium.support.ui.ExpectedConditions.textToBe;
import static org.openqa.selenium.support.ui.ExpectedConditions.visibilityOfElementLocated;

import academy.framework.StoreExtension;
import academy.framework.clients.OrdersClient;
import academy.framework.clients.Types.Order;
import academy.framework.clients.Types.Status;
import academy.framework.pages.OrdersPage;
import academy.framework.pages.OrdersPage.Column;
import academy.support.StoreServer;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.WebDriverWait;

// M2.14 UI + API together (Selenium + Java track)
// These tests ARE ALREADY WRITTEN. Complete ordersPage in academy/framework/Fixtures.java:
// it must sign in WITHOUT going through the login screen, storing username and token
// in localStorage, and then open the orders page.
//
// The idea: prepare data through the API (fast and stable) and check through the UI only what matters.
// Compare the time of these tests with the M2.4 tests, which sign in through the UI.
//   mvn test -Dtest='academy/level2/m2_14_ui_and_api/**'

@ExtendWith(StoreExtension.class)
class UiAndApiLabTest {
    private static final By DETAIL_STATUS = By.cssSelector("[data-testid='detail-status']");

    @Test
    void anOrderCreatedThroughTheApiShowsUpInTheTable(OrdersClient orders, OrdersPage ordersPage, WebDriverWait wait) {
        String customer = uniqueCustomer("Api");
        Order order = orders.createOk(newOrder().withCustomer(customer));
        ordersPage.searchCustomer(customer);
        wait.until(textToBe(ordersPage.cell(order.id(), Column.STATUS), "pending"));
    }

    @Test
    void aStatusChangeThroughTheApiShowsInTheDetails(OrdersClient orders, OrdersPage ordersPage, WebDriverWait wait) {
        String customer = uniqueCustomer("Status");
        Order order = orders.createOk(newOrder().withCustomer(customer));
        orders.changeStatusOk(order.id(), Status.PAID);
        orders.changeStatusOk(order.id(), Status.SHIPPED);
        ordersPage.searchCustomer(customer);
        ordersPage.viewDetails(order.id());
        wait.until(textToBe(DETAIL_STATUS, "shipped"));
    }

    @Test
    void payingThroughTheUiIsReflectedInTheApi(OrdersClient orders, OrdersPage ordersPage, WebDriverWait wait) {
        String customer = uniqueCustomer("Ui");
        Order order = orders.createOk(newOrder().withCustomer(customer));
        ordersPage.searchCustomer(customer);
        WebElement details = ordersPage.viewDetails(order.id());
        details.findElement(By.id("pay")).click();
        wait.until(textToBe(DETAIL_STATUS, "paid"));

        // The source of truth is the API.
        assertEquals(Status.PAID, orders.getOne(order.id()).as(Order.class).status());
    }

    @Test
    void notesSavedThroughTheApiShowInTheDetails(OrdersClient orders, OrdersPage ordersPage, WebDriverWait wait) {
        String customer = uniqueCustomer("Notes");
        Order order = orders.createOk(newOrder().withCustomer(customer));
        orders.updateNotes(order.id(), "Ring the bell twice");
        ordersPage.searchCustomer(customer);
        ordersPage.viewDetails(order.id());
        wait.until(textToBe(By.cssSelector("[data-testid='detail-notes']"), "Ring the bell twice"));
    }

    @Test
    void withAnExpiredTokenThePageGoesBackToTheLogin(WebDriver driver, WebDriverWait wait) {
        driver.get(StoreServer.BASE_URL + "/health");
        ((JavascriptExecutor) driver).executeScript(
                "localStorage.setItem('username', 'standard'); localStorage.setItem('token', 'tk-expired');");
        driver.get(StoreServer.BASE_URL + "/orders.html");
        wait.until(visibilityOfElementLocated(By.xpath("//h1[normalize-space()='Sign in']")));
    }
}

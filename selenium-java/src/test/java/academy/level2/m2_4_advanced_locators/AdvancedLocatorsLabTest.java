package academy.level2.m2_4_advanced_locators;

import static academy.framework.data.Generators.newOrder;
import static academy.framework.data.Generators.uniqueCustomer;
import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.openqa.selenium.support.ui.ExpectedConditions.invisibilityOfElementLocated;
import static org.openqa.selenium.support.ui.ExpectedConditions.numberOfElementsToBe;
import static org.openqa.selenium.support.ui.ExpectedConditions.textToBe;
import static org.openqa.selenium.support.ui.ExpectedConditions.textToBePresentInElement;

import academy.framework.StoreExtension;
import academy.framework.clients.ApiClient;
import academy.framework.clients.Types.Order;
import academy.framework.components.Header.Section;
import academy.framework.pages.OrdersPage;
import academy.framework.pages.OrdersPage.Column;
import academy.framework.pages.ProductsPage;
import academy.support.StoreServer;
import io.restassured.RestAssured;
import io.restassured.http.ContentType;
import java.util.ArrayList;
import java.util.List;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.WebDriverWait;

// M2.4 Advanced locators and strategy (Selenium + Java track)
// These tests ARE ALREADY WRITTEN. Complete academy/framework/pages/OrdersPage.java.
// Each test creates its own orders through the API with a unique customer: that way it never depends
// on another test's data or on the order of the table.
//   mvn test -Dtest='academy/level2/m2_4_advanced_locators/**'

@ExtendWith(StoreExtension.class)
class AdvancedLocatorsLabTest {
    private OrdersPage orders;
    private WebDriverWait wait;

    static List<Order> createOrders(String customer, int count) {
        String token = ApiClient.getToken("standard");
        List<Order> created = new ArrayList<>();
        for (int i = 0; i < count; i++) {
            created.add(RestAssured.given()
                    .baseUri(StoreServer.BASE_URL)
                    .header("Authorization", "Bearer " + token)
                    .contentType(ContentType.JSON)
                    .body(newOrder().withCustomer(customer))
                    .when().post("/api/orders")
                    .then().statusCode(201)
                    .extract().as(Order.class));
        }
        return created;
    }

    @BeforeEach
    void goToOrders(ProductsPage productsPage, WebDriver driver, WebDriverWait wait) {
        // Logs in through the UI (M2.3 fixture) and goes to Orders.
        productsPage.header.goTo(Section.ORDERS);
        this.orders = new OrdersPage(driver);
        this.wait = wait;
    }

    @Test
    void searchingForACustomerLeavesOnlyTheirOrders() {
        String customer = uniqueCustomer("Search");
        createOrders(customer, 2);
        orders.searchCustomer(customer);
        wait.until(numberOfElementsToBe(orders.rows(), 2));
    }

    @Test
    void orderRowDoesNotConfuse1With12() {
        wait.until(numberOfElementsToBe(orders.orderRow(1), 1));
        String text = wait.until(d -> d.findElement(orders.orderRow(1))).getText();
        assertFalse(text.contains("#12"), "the row of #1 should not be the row of #12: " + text);
    }

    @Test
    void cellFindsTheColumnByItsHeader() {
        String customer = uniqueCustomer("Cell");
        Order order = createOrders(customer, 1).get(0);
        orders.searchCustomer(customer);
        wait.until(textToBe(orders.cell(order.id(), Column.CUSTOMER), customer));
        wait.until(textToBe(orders.cell(order.id(), Column.STATUS), "pending"));
        wait.until(textToBe(orders.cell(order.id(), Column.TOTAL), "$498 MXN"));
    }

    @Test
    void filterByStatus() {
        orders.filterByStatus("Delivered");
        // A custom wait: every visible status cell says "delivered" (and there is at least one).
        wait.until(d -> {
            List<String> statuses = d.findElements(orders.columnCells(Column.STATUS)).stream()
                    .map(WebElement::getText).toList();
            return !statuses.isEmpty() && statuses.stream().allMatch("delivered"::equals);
        });
    }

    @Test
    void pagination() {
        String customer = uniqueCustomer("Pages");
        createOrders(customer, 7); // 5 per page → 2 pages
        orders.searchCustomer(customer);
        wait.until(textToBe(orders.currentPage(), "Page 1 of 2"));
        wait.until(numberOfElementsToBe(orders.rows(), 5));
        orders.nextPage();
        wait.until(textToBe(orders.currentPage(), "Page 2 of 2"));
        wait.until(numberOfElementsToBe(orders.rows(), 2));
    }

    @Test
    void theDetailsOpenInADialogAndAllowPaying() {
        String customer = uniqueCustomer("Details");
        Order order = createOrders(customer, 1).get(0);
        orders.searchCustomer(customer);

        WebElement details = orders.viewDetails(order.id());
        wait.until(textToBePresentInElement(details.findElement(By.tagName("h2")), "Order #" + order.id()));
        wait.until(textToBePresentInElement(details.findElement(By.cssSelector("[data-testid='detail-customer']")), customer));

        details.findElement(By.id("pay")).click();
        wait.until(textToBe(By.cssSelector("[data-testid='detail-status']"), "paid"));

        // Paying twice is not allowed: the dialog shows the API error.
        details.findElement(By.id("pay")).click();
        wait.until(textToBe(By.id("detail-error"), "Transition not allowed: paid → paid"));

        details.findElement(By.id("close")).click();
        wait.until(invisibilityOfElementLocated(orders.details()));
        wait.until(textToBe(orders.cell(order.id(), Column.STATUS), "paid"));
    }
}

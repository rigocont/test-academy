package academy.level3.m3_7_security_and_observability;

import static academy.framework.data.Generators.newOrder;
import static academy.framework.data.Generators.uniqueCustomer;
import static io.restassured.RestAssured.given;
import static org.hamcrest.Matchers.equalTo;
import static org.hamcrest.Matchers.matchesPattern;
import static org.hamcrest.Matchers.not;
import static org.junit.jupiter.api.Assertions.assertNull;
import static org.openqa.selenium.support.ui.ExpectedConditions.numberOfElementsToBe;
import static org.openqa.selenium.support.ui.ExpectedConditions.visibilityOfElementLocated;

import academy.framework.clients.ApiClient;
import academy.support.Store;
import academy.support.StoreServer;
import academy.support.UiTest;
import io.restassured.RestAssured;
import io.restassured.http.ContentType;
import io.restassured.http.Method;
import java.util.Map;
import org.junit.jupiter.api.BeforeAll;
import org.junit.jupiter.api.Nested;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.CsvSource;
import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;

class SecurityLabTest {
    @BeforeAll
    static void configure() {
        StoreServer.ensureRunning();
        RestAssured.baseURI = StoreServer.BASE_URL;
    }

    @ParameterizedTest(name = "{0} {1} without a token answers 401")
    @CsvSource({"GET, /api/orders", "POST, /api/orders", "PATCH, /api/orders/1", "DELETE, /api/orders/1", "POST, /api/reports"})
    void withoutATokenAnswers401(String method, String route) {
        given().when().request(Method.valueOf(method), route).then().statusCode(401);
    }

    @ParameterizedTest(name = "{0} {1} with an invalid token answers 401")
    @CsvSource({"GET, /api/orders", "POST, /api/orders", "PATCH, /api/orders/1", "DELETE, /api/orders/1", "POST, /api/reports"})
    void withAnInvalidTokenAnswers401(String method, String route) {
        given().header("Authorization", "Bearer made-up").when().request(Method.valueOf(method), route).then().statusCode(401);
    }

    @Test
    void aLockedUserDoesNotGetAToken() {
        given().contentType(ContentType.JSON)
            .body(Map.of("username", "locked", "password", "secret123"))
            .when().post("/api/login")
            .then().statusCode(403);
    }

    @Test
    void theClientCannotSetStatusOrTotalMassAssignment() {
        var order = newOrder();
        given().auth().oauth2(ApiClient.getToken("standard")).contentType(ContentType.JSON)
            .body(Map.of("customer", order.customer(), "zip", order.zip(), "products", order.products(),
                    "status", "delivered", "total", 1, "id", 99999))
            .when().post("/api/orders")
            .then().statusCode(201)
            .body("status", equalTo("pending"))
            .body("total", not(equalTo(1)))
            .body("id", not(equalTo(99999)));
    }

    @Nested
    class InTheInterface extends UiTest {
        @Test
        void theCustomerNameIsShownAsTextNotAsHtmlXss() {
            String suffix = uniqueCustomer("X");
            String customer = "<img src=x onerror=window.xss=1>" + suffix;
            given().auth().oauth2(ApiClient.getToken("standard")).contentType(ContentType.JSON)
                .body(newOrder().withCustomer(customer))
                .when().post("/api/orders").then().statusCode(201);

            Store.logIn(driver);
            open("/orders.html");
            wait.until(visibilityOfElementLocated(By.cssSelector("tbody tr")));
            ((JavascriptExecutor) driver).executeScript(
                    "arguments[0].value = arguments[1]; arguments[0].dispatchEvent(new Event('input', { bubbles: true }));",
                    driver.findElement(By.id("customer")), suffix);
            wait.until(numberOfElementsToBe(By.xpath("//tbody/tr[td[contains(., '<img')]]"), 1));
            assertNull(((JavascriptExecutor) driver).executeScript("return window.xss;"));
        }
    }

    @Test
    void everyResponseHasACorrelationId() {
        given().header("X-Request-Id", "test-123").when().get("/health")
            .then().header("X-Request-Id", "test-123");
        given().when().get("/health")
            .then().header("X-Request-Id", matchesPattern("^[0-9a-f]{8}-[0-9a-f]{4}-[0-9a-f]{4}-[0-9a-f]{4}-[0-9a-f]{12}$"));
    }
}

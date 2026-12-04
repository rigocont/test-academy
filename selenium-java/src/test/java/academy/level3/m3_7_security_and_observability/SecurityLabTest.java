package academy.level3.m3_7_security_and_observability;

import static academy.framework.data.Generators.newOrder;
import static academy.framework.data.Generators.uniqueCustomer;
import static academy.support.Unsolved.unsolved;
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

// M3.7 Lab: basic security and observability tests (Selenium + Java track)
// These tests do NOT replace a security audit. They cover the mistakes a QA
// can catch on every PR: unprotected routes, unescaped data and fields the client must not control.
//   mvn test -Dtest='academy/level3/m3_7_security_and_observability/**'

class SecurityLabTest {
    @BeforeAll
    static void configure() {
        StoreServer.ensureRunning();
        RestAssured.baseURI = StoreServer.BASE_URL;
    }

    // Protected routes: GET /api/orders, POST /api/orders, PATCH /api/orders/1, DELETE /api/orders/1, POST /api/reports
    // TODO: turn this test into TWO @ParameterizedTest with @CsvSource({"GET, /api/orders", ...}):
    //       one without a token and one with "Bearer made-up". Both expect 401.
    //       given().request(Method.valueOf(method), route)
    @Test
    void authorizationMatrix() {
        unsolved("replace this test with the parameterized tests over the protected routes");
    }

    @Test
    void aLockedUserDoesNotGetAToken() {
        unsolved("send POST /api/login with username \"locked\" and password \"secret123\"; check status 403");
    }

    @Test
    void theClientCannotSetStatusOrTotalMassAssignment() {
        unsolved("create an order also sending status \"delivered\", total 1 and id 99999 (use a Map); check that the response has "
                + "status \"pending\", a total other than 1 and an id other than 99999");
    }

    @Nested
    class InTheInterface extends UiTest {
        @Test
        void theCustomerNameIsShownAsTextNotAsHtmlXss() {
            // An order whose customer contains HTML. If the page inserts it without escaping, the script runs.
            String suffix = uniqueCustomer("X");
            String customer = "<img src=x onerror=window.xss=1>" + suffix;
            unsolved("create the order through the API with that customer, log in, go to /orders.html, filter by the suffix, check "
                    + "that the row shows the literal text \"<img\" and that executeScript(\"return window.xss\") is null");
        }
    }

    @Test
    void everyResponseHasACorrelationId() {
        unsolved("send GET /health with the header X-Request-Id \"test-123\" and check that the response returns it; "
                + "without the header, check that the response has an id in UUID format");
    }
}

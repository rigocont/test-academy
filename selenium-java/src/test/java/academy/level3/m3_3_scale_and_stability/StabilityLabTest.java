package academy.level3.m3_3_scale_and_stability;

import static academy.framework.data.Generators.newOrder;
import static academy.framework.data.Generators.uniqueCustomer;
import static academy.framework.support.Steps.step;
import static academy.support.Unsolved.unsolved;
import static io.restassured.RestAssured.given;
import static org.hamcrest.Matchers.equalTo;
import static org.openqa.selenium.support.ui.ExpectedConditions.numberOfElementsToBe;
import static org.openqa.selenium.support.ui.ExpectedConditions.textToBePresentInElementLocated;
import static org.openqa.selenium.support.ui.ExpectedConditions.visibilityOfElementLocated;

import academy.framework.clients.ApiClient;
import academy.support.Store;
import academy.support.StoreServer;
import academy.support.UiTest;
import io.restassured.builder.RequestSpecBuilder;
import io.restassured.http.ContentType;
import io.restassured.specification.RequestSpecification;
import java.util.Map;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.RepeatedTest;
import org.junit.jupiter.api.Test;
import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebElement;

// M3.3 Lab: a suite that "passes on my machine" but fails in parallel (Selenium + Java track).
// Each test comes with the problematic version in a comment. Write the stable version.
// Your version must pass repeated and in parallel (JUnit 5 runs the methods of this class at the same time):
//   mvn test -Dtest='academy/level3/m3_3_scale_and_stability/StabilityLabTest' \
//     -Djunit.jupiter.execution.parallel.enabled=true -Djunit.jupiter.execution.parallel.mode.default=concurrent

class StabilityLabTest extends UiTest {
    RequestSpecification api;

    @BeforeEach
    void createApiSpec() {
        api = new RequestSpecBuilder()
                .setBaseUri(StoreServer.BASE_URL)
                .setContentType(ContentType.JSON)
                .addHeader("Authorization", "Bearer " + ApiClient.getToken("standard"))
                .build();
    }

    @RepeatedTest(5)
    void eachTestCreatesAndSearchesOnlyItsOwnData() {
        // Problematic version:
        //   given().spec(api).body(newOrder().withCustomer("Fixed Customer")).post("/api/orders");
        //   given().spec(api).queryParam("customer", "Fixed Customer").get("/api/orders")
        //       .then().body("total", equalTo(1));   // the 2nd repetition finds 2, the 3rd finds 3...
        unsolved("create an order with uniqueCustomer() and check that GET /api/orders?customer=<that name> returns total 1");
    }

    @Test
    void waitForAStateNotForTime() {
        // Problematic version:
        //   Store.logIn(driver);
        //   Thread.sleep(500);                                                  // sometimes the API takes 700 ms
        //   assertEquals(6, driver.findElements(By.tagName("article")).size()); // findElements does not wait
        unsolved("log in and check that there are 6 articles with a wait that retries (numberOfElementsToBe)");
    }

    @Test
    void doNotDependOnTheOrderOfTheTable() {
        // Problematic version:
        //   ... create an order ...
        //   open("/orders.html");
        //   List<WebElement> rows = driver.findElements(By.cssSelector("tbody tr"));
        //   assertTrue(rows.get(rows.size() - 1).getText().contains("QA Customer")); // other tests also create orders
        unsolved("create an order through the API with a unique customer, log in, go to /orders.html, filter by that "
                + "customer and check that the row with that customer shows \"pending\"");
    }

    @Test
    void splitTheStepsSoTheReportIsReadable() {
        // In a report with 500 tests, "expected: <200> but was: <409>" says nothing.
        // With Steps.step() the failure shows the business step where it broke.
        unsolved("in a step \"create order\" create an order through the API; in a step \"pay order\" change it to paid "
                + "with PATCH; in a step \"check status\" get the order and check status \"paid\"");
    }
}

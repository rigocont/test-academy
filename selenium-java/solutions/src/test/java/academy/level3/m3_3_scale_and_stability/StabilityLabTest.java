package academy.level3.m3_3_scale_and_stability;

import static academy.framework.data.Generators.newOrder;
import static academy.framework.data.Generators.uniqueCustomer;
import static academy.framework.support.Steps.step;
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
        String customer = uniqueCustomer();
        given().spec(api).body(newOrder().withCustomer(customer)).when().post("/api/orders").then().statusCode(201);
        given().spec(api).queryParam("customer", customer)
            .when().get("/api/orders")
            .then().statusCode(200).body("total", equalTo(1));
    }

    @Test
    void waitForAStateNotForTime() {
        Store.logIn(driver);
        wait.until(numberOfElementsToBe(By.tagName("article"), 6));
    }

    @Test
    void doNotDependOnTheOrderOfTheTable() {
        String customer = uniqueCustomer();
        given().spec(api).body(newOrder().withCustomer(customer)).when().post("/api/orders").then().statusCode(201);
        Store.logIn(driver);
        open("/orders.html");
        // Wait for the initial load: if you filter before it, that response can arrive later and overwrite your filter.
        wait.until(visibilityOfElementLocated(By.cssSelector("tbody tr")));
        WebElement search = driver.findElement(By.id("customer"));
        ((JavascriptExecutor) driver).executeScript(
                "arguments[0].value = arguments[1]; arguments[0].dispatchEvent(new Event('input', { bubbles: true }));",
                search, customer);
        By row = By.xpath("//table[@aria-label='Orders']/tbody/tr[td[normalize-space()='" + customer + "']]");
        wait.until(numberOfElementsToBe(row, 1));
        wait.until(textToBePresentInElementLocated(row, "pending"));
    }

    @Test
    void splitTheStepsSoTheReportIsReadable() {
        int id = step("create order", () ->
                given().spec(api).body(newOrder()).when().post("/api/orders")
                    .then().statusCode(201).extract().<Integer>path("id"));
        step("pay order", () ->
                given().spec(api).body(Map.of("status", "paid")).when().patch("/api/orders/" + id)
                    .then().statusCode(200));
        step("check status", () ->
                given().spec(api).when().get("/api/orders/" + id)
                    .then().statusCode(200).body("status", equalTo("paid")));
    }
}

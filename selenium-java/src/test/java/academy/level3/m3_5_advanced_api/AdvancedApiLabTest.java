package academy.level3.m3_5_advanced_api;

import static academy.framework.data.Generators.newOrder;
import static academy.support.Unsolved.unsolved;
import static io.restassured.RestAssured.given;
import static io.restassured.module.jsv.JsonSchemaValidator.matchesJsonSchemaInClasspath;
import static org.awaitility.Awaitility.await;
import static org.hamcrest.Matchers.equalTo;
import static org.hamcrest.Matchers.greaterThan;
import static org.junit.jupiter.api.Assertions.assertFalse;

import academy.framework.clients.ApiClient;
import academy.support.StoreServer;
import io.restassured.builder.RequestSpecBuilder;
import io.restassured.http.ContentType;
import io.restassured.specification.RequestSpecification;
import java.time.Duration;
import java.util.Map;
import org.junit.jupiter.api.BeforeAll;
import org.junit.jupiter.api.Test;

// M3.5 Lab: contract tests and asynchronous APIs (Selenium + Java track)
// A JSON Schema describes the SHAPE of a response. If the backend changes a field, the test fails with
// a message that says exactly which field changed. REST Assured checks it with:
//   .then().body(matchesJsonSchemaInClasspath("schemas/order.json"))
// First complete the schemas in src/test/resources/schemas (error.json is the example). Then each test.
// For the asynchronous report use Awaitility instead of Thread.sleep:
//   await().atMost(Duration.ofSeconds(5)).until(() -> <ask the API>, equalTo("ready"));
//   mvn test -Dtest='academy/level3/m3_5_advanced_api/**'

class AdvancedApiLabTest {
    static RequestSpecification api;

    @BeforeAll
    static void createSpec() {
        StoreServer.ensureRunning();
        api = new RequestSpecBuilder()
                .setBaseUri(StoreServer.BASE_URL)
                .setContentType(ContentType.JSON)
                .addHeader("Authorization", "Bearer " + ApiClient.getToken("standard"))
                .build();
    }

    /** Simulates that the backend renamed "total" to "amount". */
    static final String NEW_RESPONSE = """
            {"id": 1, "customer": "Ana", "zip": "06600", "products": [{"id": 4, "quantity": 1}],
             "amount": 249, "status": "pending", "notes": ""}""";

    @Test
    void theOrderListMeetsTheContract() {
        unsolved("GET /api/orders and check the body with schemas/orders-page.json");
    }

    @Test
    void aCreatedOrderMeetsTheContract() {
        unsolved("create an order with newOrder() and check the 201 response with schemas/order.json");
    }

    @Test
    void errorsHaveAContractToo() {
        unsolved("create an order with zip \"abc\"; check status 400 and the body with schemas/error.json");
    }

    @Test
    void theSchemaDetectsAContractChange() {
        unsolved("check that matchesJsonSchemaInClasspath(\"schemas/order.json\").matches(NEW_RESPONSE) is false");
    }

    @Test
    void anAsynchronousReportEndsUpReady() {
        // POST /api/reports answers 202 right away; the result arrives about 1.5 s later.
        unsolved("create a report with { status: \"paid\" } (expect 202), poll GET /api/reports/{id} with Awaitility "
                + "until status is \"ready\" (at most 5 s), and check the final body with schemas/report.json and orders > 0");
    }
}

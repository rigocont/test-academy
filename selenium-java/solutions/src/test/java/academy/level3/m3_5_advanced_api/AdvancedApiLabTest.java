package academy.level3.m3_5_advanced_api;

import static academy.framework.data.Generators.newOrder;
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
        given().spec(api).when().get("/api/orders")
            .then().statusCode(200).body(matchesJsonSchemaInClasspath("schemas/orders-page.json"));
    }

    @Test
    void aCreatedOrderMeetsTheContract() {
        given().spec(api).body(newOrder()).when().post("/api/orders")
            .then().statusCode(201).body(matchesJsonSchemaInClasspath("schemas/order.json"));
    }

    @Test
    void errorsHaveAContractToo() {
        given().spec(api).body(newOrder().withZip("abc")).when().post("/api/orders")
            .then().statusCode(400).body(matchesJsonSchemaInClasspath("schemas/error.json"));
    }

    @Test
    void theSchemaDetectsAContractChange() {
        assertFalse(matchesJsonSchemaInClasspath("schemas/order.json").matches(NEW_RESPONSE));
    }

    @Test
    void anAsynchronousReportEndsUpReady() {
        int id = given().spec(api).body(Map.of("status", "paid"))
            .when().post("/api/reports")
            .then().statusCode(202).extract().path("id");

        await().atMost(Duration.ofSeconds(5)).pollInterval(Duration.ofMillis(200))
            .until(() -> given().spec(api).get("/api/reports/" + id).path("status"), equalTo("ready"));

        given().spec(api).when().get("/api/reports/" + id)
            .then().statusCode(200)
            .body(matchesJsonSchemaInClasspath("schemas/report.json"))
            .body("result.orders", greaterThan(0));
    }
}

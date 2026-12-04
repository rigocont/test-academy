package academy.level2.m2_13_data_driven;

import static academy.framework.data.Generators.uniqueCustomer;
import static academy.support.Unsolved.unsolved;
import static io.restassured.RestAssured.given;
import static org.hamcrest.Matchers.equalTo;

import academy.framework.clients.ApiClient;
import academy.support.StoreServer;
import io.restassured.builder.RequestSpecBuilder;
import io.restassured.http.ContentType;
import io.restassured.response.Response;
import io.restassured.specification.RequestSpecification;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.stream.Stream;
import org.junit.jupiter.api.BeforeAll;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.Arguments;
import org.junit.jupiter.params.provider.CsvFileSource;
import org.junit.jupiter.params.provider.CsvSource;
import org.junit.jupiter.params.provider.MethodSource;

// M2.13 Data-driven tests (Selenium + Java track: JUnit 5 parameterized tests)
// A single test written once, which runs with lots of data.
// In JUnit 5 you do it with @ParameterizedTest and a source of cases:
//   @CsvSource      cases written in the test, one per line
//   @MethodSource   cases built by a static method (Stream<Arguments>), for objects or computed data
//   @CsvFileSource  cases read from a CSV file in src/test/resources
//   mvn test -Dtest='academy/level2/m2_13_data_driven/**'

class DataDrivenLabTest {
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

    /** A valid order as a Map, so a case can put anything in it (a decimal, an empty text...). */
    static Map<String, Object> order(Map<String, Object> changes) {
        Map<String, Object> order = new HashMap<>(Map.of(
                "customer", uniqueCustomer(),
                "zip", "06600",
                "products", List.of(Map.of("id", 4, "quantity", 2))));
        order.putAll(changes);
        return order;
    }

    static Response create(Map<String, Object> order) {
        return given().spec(api).body(order).when().post("/api/orders");
    }

    // ---------- 1. Example: cases inline with @CsvSource ----------
    // The name shows each case in the report: "zip code 4 digits (0660) → 400".
    @ParameterizedTest(name = "zip code {2} ({0}) → {1}")
    @CsvSource({
        "0660,   400, 4 digits",
        "06600,  201, 5 digits",
        "066000, 400, 6 digits",
        "0660A,  400, with a letter",
    })
    void zipCode(String zip, int status, String reason) {
        create(order(Map.of("zip", zip))).then().statusCode(status);
    }

    // ---------- 2. Boundary values for the quantity (between 1 and 10) ----------
    // TODO: a @ParameterizedTest with @MethodSource that includes 0, 1, 10 and 11, and a decimal (2.5).
    //       The invalid ones answer 400 with "Quantity must be an integer between 1 and 10".

    // ---------- 3. Equivalence partitions for the customer name (2 to 50 characters) ----------
    // TODO: one case per partition: empty, 1 character, 2, 50, 51 and only spaces.
    //       The invalid ones answer 400 with "Customer must be between 2 and 50 characters".

    // ---------- 4. Cases from a file ----------
    // The expected prices live in src/test/resources/data/products.csv.
    // TODO: @CsvFileSource(resources = "/data/products.csv", numLinesToSkip = 1) and one case per product
    //       that checks through the API that GET /api/products/{id}?delay=0 returns that name and price.

    @Test
    void todoQuantityCustomerAndCsvCases() {
        unsolved("write sections 2, 3 and 4 and delete this test");
    }
}

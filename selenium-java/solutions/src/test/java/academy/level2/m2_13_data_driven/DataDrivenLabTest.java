package academy.level2.m2_13_data_driven;

import static academy.framework.data.Generators.uniqueCustomer;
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
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.Arguments;
import org.junit.jupiter.params.provider.CsvFileSource;
import org.junit.jupiter.params.provider.CsvSource;
import org.junit.jupiter.params.provider.MethodSource;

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

    // ---------- 2. Boundary values for the quantity ----------
    static final String QUANTITY_ERROR = "Quantity must be an integer between 1 and 10";

    static Stream<Arguments> quantities() {
        return Stream.of(
                Arguments.of(0, 400),
                Arguments.of(1, 201),
                Arguments.of(10, 201),
                Arguments.of(11, 400),
                Arguments.of(2.5, 400));
    }

    @ParameterizedTest(name = "quantity {0} → {1}")
    @MethodSource("quantities")
    void quantity(Number quantity, int status) {
        Response response = create(order(Map.of("products", List.of(Map.of("id", 1, "quantity", quantity)))));
        response.then().statusCode(status);
        if (status == 400) response.then().body("error", equalTo(QUANTITY_ERROR));
    }

    // ---------- 3. Customer name partitions ----------
    static final String CUSTOMER_ERROR = "Customer must be between 2 and 50 characters";

    static Stream<Arguments> customers() {
        return Stream.of(
                Arguments.of("empty", "", 400),
                Arguments.of("1 character", "A", 400),
                Arguments.of("2 characters", "Al", 201),
                Arguments.of("50 characters", "A".repeat(50), 201),
                Arguments.of("51 characters", "A".repeat(51), 400),
                Arguments.of("only spaces", "     ", 400));
    }

    @ParameterizedTest(name = "customer {0} → {2}")
    @MethodSource("customers")
    void customer(String partition, String customer, int status) {
        Response response = create(order(Map.of("customer", customer)));
        response.then().statusCode(status);
        if (status == 400) response.then().body("error", equalTo(CUSTOMER_ERROR));
    }

    // ---------- 4. Cases from a file ----------
    @ParameterizedTest(name = "{1} costs {2}")
    @CsvFileSource(resources = "/data/products.csv", numLinesToSkip = 1)
    void priceAccordingToProductsCsv(int id, String name, int price, String category) {
        given().spec(api).queryParam("delay", 0)
            .when().get("/api/products/" + id)
            .then().statusCode(200)
            .body("name", equalTo(name))
            .body("price", equalTo(price));
    }
}

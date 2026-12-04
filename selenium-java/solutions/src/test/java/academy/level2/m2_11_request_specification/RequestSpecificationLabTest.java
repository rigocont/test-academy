package academy.level2.m2_11_request_specification;

import static academy.framework.data.Generators.newOrder;
import static academy.framework.data.Generators.uniqueCustomer;
import static io.restassured.RestAssured.given;
import static org.hamcrest.Matchers.empty;
import static org.hamcrest.Matchers.equalTo;
import static org.hamcrest.Matchers.everyItem;
import static org.hamcrest.Matchers.hasSize;
import static org.hamcrest.Matchers.not;
import static org.junit.jupiter.api.Assertions.assertEquals;

import academy.framework.clients.Types.NewOrder;
import academy.support.StoreServer;
import io.restassured.builder.RequestSpecBuilder;
import io.restassured.http.ContentType;
import io.restassured.path.json.JsonPath;
import io.restassured.specification.RequestSpecification;
import java.util.List;
import java.util.Map;
import org.junit.jupiter.api.BeforeAll;
import org.junit.jupiter.api.Test;

class RequestSpecificationLabTest {
    static RequestSpecification api;

    @BeforeAll
    static void createSpec() {
        StoreServer.ensureRunning();
        String token = given().baseUri(StoreServer.BASE_URL).contentType(ContentType.JSON)
                .body(Map.of("username", "standard", "password", "secret123"))
                .when().post("/api/login")
                .then().statusCode(200).extract().path("token");

        api = new RequestSpecBuilder()
                .setBaseUri(StoreServer.BASE_URL)
                .setContentType(ContentType.JSON)
                .addHeader("Authorization", "Bearer " + token)
                .build();
    }

    @Test
    void theSpecAlreadyCarriesTheToken() {
        given().spec(api).when().get("/api/orders").then().statusCode(200);
    }

    @Test
    void createAndFetchAnOrder() {
        NewOrder data = newOrder();
        String created = given().spec(api).body(data)
            .when().post("/api/orders")
            .then().statusCode(201)
            .body("customer", equalTo(data.customer()))
            .body("zip", equalTo(data.zip()))
            .body("total", equalTo(498))
            .body("status", equalTo("pending"))
            .body("notes", equalTo(""))
            .extract().asString();
        int id = JsonPath.from(created).getInt("id");
        String fetched = given().spec(api).when().get("/api/orders/" + id).then().statusCode(200).extract().asString();
        assertEquals(created, fetched);
    }

    @Test
    void paginationPerPageAndTotal() {
        String customer = uniqueCustomer("Paged");
        for (int i = 0; i < 3; i++) {
            given().spec(api).body(newOrder().withCustomer(customer)).when().post("/api/orders").then().statusCode(201);
        }
        given().spec(api).queryParam("customer", customer).queryParam("perPage", 2)
            .when().get("/api/orders")
            .then().statusCode(200).body("data", hasSize(2)).body("total", equalTo(3));
        given().spec(api).queryParams(Map.of("customer", customer, "perPage", 2, "page", 2))
            .when().get("/api/orders")
            .then().statusCode(200).body("data", hasSize(1)).body("page", equalTo(2));
    }

    @Test
    void filterByStatus() {
        given().spec(api).queryParams(Map.of("status", "cancelled", "perPage", 50))
            .when().get("/api/orders")
            .then().statusCode(200)
            .body("data", not(empty()))
            .body("data.status", everyItem(equalTo("cancelled")));
    }

    @Test
    void postValidations() {
        given().spec(api).body(newOrder().withProducts(List.of()))
            .when().post("/api/orders")
            .then().statusCode(400).body("error", equalTo("The order needs at least one product"));
    }
}

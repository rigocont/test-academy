package academy.level2.m2_11_request_specification;

import static academy.framework.data.Generators.newOrder;
import static academy.framework.data.Generators.uniqueCustomer;
import static academy.support.Unsolved.unsolved;
import static io.restassured.RestAssured.given;

import academy.support.StoreServer;
import io.restassured.http.ContentType;
import io.restassured.specification.RequestSpecification;
import java.util.Map;
import org.junit.jupiter.api.BeforeAll;
import org.junit.jupiter.api.Test;

// M2.11 Reusing the request configuration (Selenium + Java track: RequestSpecification)
// The Java equivalent of Playwright's APIRequestContext with baseURL and extraHTTPHeaders.
// In M2.10 you repeated the base URI, the content type and the token in every call. Here you build
// a RequestSpecification ONCE per class and every test starts from it:  given().spec(api)...
//   mvn test -Dtest='academy/level2/m2_11_request_specification/**'

class RequestSpecificationLabTest {
    static RequestSpecification api;

    @BeforeAll
    static void createSpec() {
        StoreServer.ensureRunning();
        // Example: an anonymous request to get the token.
        String token = given().baseUri(StoreServer.BASE_URL).contentType(ContentType.JSON)
                .body(Map.of("username", "standard", "password", "secret123"))
                .when().post("/api/login")
                .then().statusCode(200).extract().path("token");

        // TODO: api = new RequestSpecBuilder().setBaseUri(...).setContentType(...).addHeader("Authorization", ...).build();
    }

    @Test
    void theSpecAlreadyCarriesTheToken() {
        unsolved("with given().spec(api), GET /api/orders without adding headers must give 200");
    }

    @Test
    void createAndFetchAnOrder() {
        unsolved("POST newOrder(), check 201, total 498, status pending and notes \"\"; then GET by id and compare the bodies");
    }

    @Test
    void paginationPerPageAndTotal() {
        unsolved("create 3 orders for the same uniqueCustomer(); list with customer and perPage=2: 2 items and total 3; page 2 has 1");
    }

    @Test
    void filterByStatus() {
        unsolved("list with status=cancelled and perPage=50 and check that every item is cancelled (everyItem(equalTo(...)))");
    }

    @Test
    void postValidations() {
        unsolved("send newOrder().withProducts(List.of()) and check 400 with \"The order needs at least one product\"");
    }
}

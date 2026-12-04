package academy.level2.m2_10_rest_in_depth;

import static academy.framework.data.Generators.newOrder;
import static academy.support.Unsolved.unsolved;
import static io.restassured.RestAssured.given;
import static org.hamcrest.Matchers.containsString;
import static org.hamcrest.Matchers.equalTo;
import static org.hamcrest.Matchers.matchesPattern;
import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertNotEquals;

import academy.framework.clients.Types.NewOrder;
import academy.support.StoreServer;
import io.restassured.RestAssured;
import io.restassured.http.ContentType;
import java.util.List;
import java.util.Map;
import org.junit.jupiter.api.BeforeAll;
import org.junit.jupiter.api.Test;


// M2.10 REST in depth: authentication, idempotency and headers (Selenium + Java track, REST Assured)
// Orders API: see app/orders.mjs. Every route requires  Authorization: Bearer <token>.
// token() below already gets one. given().auth().oauth2(token) sends "Authorization: Bearer <token>".
// In M2.11 you stop repeating it.
//   mvn test -Dtest='academy/level2/m2_10_rest_in_depth/**'

class RestInDepthLabTest {

    @BeforeAll
    static void configure() {
        StoreServer.ensureRunning();
        RestAssured.baseURI = StoreServer.BASE_URL;
    }

    static String token() {
        return given().contentType(ContentType.JSON)
                .body(Map.of("username", "standard", "password", "secret123"))
                .when().post("/api/login")
                .then().statusCode(200)
                .extract().path("token");
    }

    @Test
    void exampleLoginThroughTheApiReturnsAToken() {
        given().contentType(ContentType.JSON)
            .body(Map.of("username", "standard", "password", "secret123"))
            .when().post("/api/login")
            .then()
            .statusCode(200)
            .contentType(containsString("application/json"))
            .body("token", matchesPattern("^tk-[0-9a-f]{24}$"))
            .body("username", equalTo("standard"));
    }

    @Test
    void loginWrongPasswordIs401AndLockedUserIs403() {
        unsolved("check both cases and the error message of each one");
    }

    @Test
    void withoutATokenTheOrdersApiResponds401() {
        unsolved("GET /api/orders without the header, with \"Bearer made-up\" and with the token without the word Bearer");
    }

    @Test
    void getIsSafeAndIdempotentItChangesNothing() {
        unsolved("get a token, fetch order 1 twice and check that both bodies are equal (extract().asString())");
    }

    @Test
    void putIsIdempotentRepeatingItLeavesTheSameResult() {
        unsolved("create an order, PUT /api/orders/{id}/notes twice with the same text and compare");
    }

    @Test
    void postIsNotIdempotentRepeatingItCreatesTwoResources() {
        unsolved("send the same newOrder() twice and check that the ids are different");
    }

    @Test
    void deleteTheSecondTimeTheResourceNoLongerExists() {
        unsolved("create an order, delete it (204) and delete it again (404)");
    }
}

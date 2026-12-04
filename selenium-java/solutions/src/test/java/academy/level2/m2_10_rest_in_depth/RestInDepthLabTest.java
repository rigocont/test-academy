package academy.level2.m2_10_rest_in_depth;

import static academy.framework.data.Generators.newOrder;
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
        given().contentType(ContentType.JSON)
            .body(Map.of("username", "standard", "password", "other"))
            .when().post("/api/login")
            .then().statusCode(401).body("error", equalTo("Invalid username or password"));

        given().contentType(ContentType.JSON)
            .body(Map.of("username", "locked", "password", "secret123"))
            .when().post("/api/login")
            .then().statusCode(403).body("error", equalTo("This user is locked"));
    }

    @Test
    void withoutATokenTheOrdersApiResponds401() {
        String token = token();
        given().when().get("/api/orders").then().statusCode(401);
        for (String header : List.of("Bearer made-up", token)) {
            given().header("Authorization", header)
                .when().get("/api/orders")
                .then().statusCode(401);
        }
    }

    @Test
    void getIsSafeAndIdempotentItChangesNothing() {
        String token = token();
        String first = given().auth().oauth2(token).when().get("/api/orders/1").then().statusCode(200).extract().asString();
        String second = given().auth().oauth2(token).when().get("/api/orders/1").then().statusCode(200).extract().asString();
        assertEquals(first, second);
    }

    @Test
    void putIsIdempotentRepeatingItLeavesTheSameResult() {
        String token = token();
        int id = given().auth().oauth2(token).contentType(ContentType.JSON).body(newOrder())
                .when().post("/api/orders").then().statusCode(201).extract().path("id");
        String path = "/api/orders/" + id + "/notes";
        Map<String, String> notes = Map.of("notes", "Leave at reception");
        String first = given().auth().oauth2(token).contentType(ContentType.JSON).body(notes)
                .when().put(path).then().statusCode(200).extract().asString();
        String second = given().auth().oauth2(token).contentType(ContentType.JSON).body(notes)
                .when().put(path).then().statusCode(200).extract().asString();
        assertEquals(first, second);
    }

    @Test
    void postIsNotIdempotentRepeatingItCreatesTwoResources() {
        String token = token();
        NewOrder data = newOrder();
        int a = given().auth().oauth2(token).contentType(ContentType.JSON).body(data)
                .when().post("/api/orders").then().statusCode(201).extract().path("id");
        int b = given().auth().oauth2(token).contentType(ContentType.JSON).body(data)
                .when().post("/api/orders").then().statusCode(201).extract().path("id");
        assertNotEquals(a, b);
    }

    @Test
    void deleteTheSecondTimeTheResourceNoLongerExists() {
        String token = token();
        int id = given().auth().oauth2(token).contentType(ContentType.JSON).body(newOrder())
                .when().post("/api/orders").then().statusCode(201).extract().path("id");
        given().auth().oauth2(token).when().delete("/api/orders/" + id).then().statusCode(204);
        given().auth().oauth2(token).when().delete("/api/orders/" + id).then().statusCode(404);
    }
}

package academy.level1.m1_9_first_api_tests;

import static io.restassured.RestAssured.given;
import static org.hamcrest.Matchers.equalTo;
import static org.hamcrest.Matchers.everyItem;
import static org.hamcrest.Matchers.hasSize;
import static org.hamcrest.Matchers.notNullValue;

import academy.support.StoreServer;
import io.restassured.RestAssured;
import io.restassured.http.ContentType;
import java.util.Map;
import org.junit.jupiter.api.BeforeAll;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

class ApiLabTest {

    @BeforeAll
    static void configure() {
        StoreServer.ensureRunning();
        RestAssured.baseURI = StoreServer.BASE_URL;
    }

    @BeforeEach
    void resetData() {
        given().when().post("/api/reset").then().statusCode(204);
    }

    @Test
    void exampleGetAProduct() {
        given()
            .when().get("/api/products/3")
            .then()
            .statusCode(200)
            .body("name", equalTo("Wireless headphones"))
            .body("price", equalTo(1299));
    }

    @Test
    void getTheProductList() {
        given().when().get("/api/products").then().statusCode(200).body("", hasSize(6));
    }

    @Test
    void getWithAQueryParam() {
        given().queryParam("category", "home")
            .when().get("/api/products")
            .then().statusCode(200)
            .body("category", everyItem(equalTo("home")));
    }

    @Test
    void getAProductThatDoesNotExist() {
        given().when().get("/api/products/999")
            .then().statusCode(404).body("error", equalTo("Product not found"));
    }

    @Test
    void postCreatesAUser() {
        given().contentType(ContentType.JSON)
            .body(Map.of("name", "Rosa Díaz", "email", "rosa@example.com"))
            .when().post("/api/users")
            .then().statusCode(201)
            .body("id", notNullValue())
            .body("name", equalTo("Rosa Díaz"))
            .body("email", equalTo("rosa@example.com"))
            .body("role", equalTo("qa"));
    }

    @Test
    void postWithAnInvalidEmail() {
        given().contentType(ContentType.JSON)
            .body(Map.of("name", "Rosa", "email", "rosa-example.com"))
            .when().post("/api/users")
            .then().statusCode(400).body("error", equalTo("Email is not valid"));
    }

    @Test
    void deleteRemovesAUser() {
        int id = given().contentType(ContentType.JSON)
            .body(Map.of("name", "Temporary", "email", "t@example.com"))
            .when().post("/api/users")
            .then().statusCode(201)
            .extract().path("id");
        given().when().delete("/api/users/" + id).then().statusCode(204);
        given().when().get("/api/users/" + id).then().statusCode(404);
    }
}

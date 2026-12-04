package academy.level1.m1_9_first_api_tests;

import static academy.support.Unsolved.unsolved;
import static io.restassured.RestAssured.given;
import static org.hamcrest.Matchers.equalTo;

import academy.support.StoreServer;
import io.restassured.RestAssured;
import org.junit.jupiter.api.BeforeAll;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

// M1.9 First API tests (Selenium + Java track, with REST Assured)
// No browser here: REST Assured sends HTTP requests and checks the response.
//   given().[body/params].when().get/post/delete(path).then().statusCode(...).body("field", equalTo(...))
// Useful Hamcrest matchers: equalTo, hasSize, everyItem, notNullValue, greaterThan.
//   mvn test -Dtest='academy/level1/m1_9_first_api_tests/**'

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
        unsolved("request /api/products, check status 200 and that the list has 6 products (body(\"\", hasSize(6)))");
    }

    @Test
    void getWithAQueryParam() {
        unsolved("request /api/products with queryParam(\"category\", \"home\") and check that every product is \"home\"");
    }

    @Test
    void getAProductThatDoesNotExist() {
        unsolved("request /api/products/999, check status 404 and the error message in the body");
    }

    @Test
    void postCreatesAUser() {
        unsolved("create a user with name and email (contentType JSON), check 201 and that the response has an id, the same data and role \"qa\"");
    }

    @Test
    void postWithAnInvalidEmail() {
        unsolved("send an email without @, check 400 and { error: \"Email is not valid\" }");
    }

    @Test
    void deleteRemovesAUser() {
        unsolved("create a user, delete it, check 204 and that a GET to that id gives 404");
    }
}

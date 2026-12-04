package academy.framework.clients;

import static io.restassured.RestAssured.given;

import academy.framework.pages.LoginPage;
import academy.support.StoreServer;
import io.restassured.builder.RequestSpecBuilder;
import io.restassured.filter.log.LogDetail;
import io.restassured.http.ContentType;
import io.restassured.specification.RequestSpecification;
import java.util.Map;

/**
 * Base class for the API clients. Already complete.
 * Every request goes out with the store's base URI, JSON and the Authorization header.
 */
public abstract class ApiClient {
    private final RequestSpecification spec;

    protected ApiClient(String token) {
        this.spec = new RequestSpecBuilder()
                .setBaseUri(StoreServer.BASE_URL)
                .setContentType(ContentType.JSON)
                .addHeader("Authorization", "Bearer " + token)
                .log(LogDetail.URI)
                .build();
    }

    /** Gets a token from the store's API for that user. */
    public static String getToken(String username) {
        return given()
                .baseUri(StoreServer.BASE_URL)
                .contentType(ContentType.JSON)
                .body(Map.of("username", username, "password", LoginPage.PASSWORD))
                .when().post("/api/login")
                .then().statusCode(200)
                .extract().path("token");
    }

    /** A request that already has base URI, JSON and the token. Continue it with .body(), .get()... */
    protected RequestSpecification request() {
        return given().spec(spec);
    }
}

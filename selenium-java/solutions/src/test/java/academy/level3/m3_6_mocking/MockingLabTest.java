package academy.level3.m3_6_mocking;

import static com.github.tomakehurst.wiremock.client.WireMock.aResponse;
import static com.github.tomakehurst.wiremock.client.WireMock.any;
import static com.github.tomakehurst.wiremock.client.WireMock.anyUrl;
import static com.github.tomakehurst.wiremock.client.WireMock.get;
import static com.github.tomakehurst.wiremock.client.WireMock.okJson;
import static com.github.tomakehurst.wiremock.client.WireMock.urlPathEqualTo;
import static com.github.tomakehurst.wiremock.core.WireMockConfiguration.options;
import static io.restassured.RestAssured.given;
import static org.openqa.selenium.support.ui.ExpectedConditions.invisibilityOfElementLocated;
import static org.openqa.selenium.support.ui.ExpectedConditions.numberOfElementsToBe;
import static org.openqa.selenium.support.ui.ExpectedConditions.textToBe;
import static org.openqa.selenium.support.ui.ExpectedConditions.textToBePresentInElementLocated;
import static org.openqa.selenium.support.ui.ExpectedConditions.visibilityOfElementLocated;

import academy.framework.clients.ApiClient;
import academy.support.StoreServer;
import academy.support.UiTest;
import com.fasterxml.jackson.databind.ObjectMapper;
import com.github.tomakehurst.wiremock.WireMockServer;
import com.github.tomakehurst.wiremock.http.Fault;
import java.time.Duration;
import java.util.List;
import java.util.Map;
import org.junit.jupiter.api.AfterAll;
import org.junit.jupiter.api.BeforeAll;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.support.ui.WebDriverWait;

class MockingLabTest extends UiTest {
    static final String ERROR_MESSAGE = "We could not load the products";
    static final By ALERT = By.cssSelector("[role=alert]");
    static WireMockServer wireMock;

    @BeforeAll
    static void startWireMock() {
        wireMock = new WireMockServer(options().dynamicPort());
        wireMock.start();
    }

    @AfterAll
    static void stopWireMock() {
        wireMock.stop();
    }

    /** Already complete: by default WireMock forwards everything to the real store, and the session is ready. */
    @BeforeEach
    void proxyToTheStoreAndSignIn() {
        wireMock.resetAll();
        wireMock.stubFor(any(anyUrl()).atPriority(10).willReturn(aResponse().proxiedFrom(StoreServer.BASE_URL)));
        // The browser talks to WireMock, so the session must live in WireMock's origin.
        String token = ApiClient.getToken("standard");
        driver.get(wireMock.baseUrl() + "/health");
        ((JavascriptExecutor) driver).executeScript(
                "localStorage.setItem('username', 'standard'); localStorage.setItem('token', arguments[0]);", token);
    }

    /** Opens a page through WireMock (not straight at the store). */
    void openThroughWireMock(String path) {
        driver.get(wireMock.baseUrl() + path);
    }

    @Test
    void showsAMessageIfTheApiAnswers500() {
        wireMock.stubFor(get(urlPathEqualTo("/api/products"))
                .willReturn(aResponse().withStatus(500).withHeader("Content-Type", "application/json").withBody("{\"error\":\"failure\"}")));
        openThroughWireMock("/products.html");
        wait.until(textToBePresentInElementLocated(ALERT, ERROR_MESSAGE));
    }

    @Test
    void showsTheProductsTheApiReturns() {
        wireMock.stubFor(get(urlPathEqualTo("/api/products"))
                .willReturn(okJson("[{\"id\":99,\"name\":\"Simulated product\",\"price\":10,\"category\":\"home\"}]")));
        openThroughWireMock("/products.html");
        wait.until(numberOfElementsToBe(By.tagName("article"), 1));
        wait.until(textToBe(By.cssSelector("article h2"), "Simulated product"));
    }

    @Test
    void changesTheRealResponse() throws Exception {
        List<Map<String, Object>> products = given().baseUri(StoreServer.BASE_URL).queryParam("delay", 0)
                .get("/api/products").then().statusCode(200).extract().jsonPath().getList("");
        products.get(0).put("price", 1);
        wireMock.stubFor(get(urlPathEqualTo("/api/products"))
                .willReturn(okJson(new ObjectMapper().writeValueAsString(products))));
        openThroughWireMock("/products.html");
        wait.until(textToBePresentInElementLocated(By.cssSelector("[data-testid='product-1']"), "$1 MXN"));
    }

    @Test
    void showsLoadingWhileTheApiIsSlow() {
        wireMock.stubFor(get(urlPathEqualTo("/api/products"))
                .willReturn(aResponse().proxiedFrom(StoreServer.BASE_URL).withFixedDelay(1500)));
        openThroughWireMock("/products.html");
        wait.until(visibilityOfElementLocated(By.id("loading")));
        new WebDriverWait(driver, Duration.ofSeconds(10)).until(numberOfElementsToBe(By.tagName("article"), 6));
        wait.until(invisibilityOfElementLocated(By.id("loading")));
    }

    @Test
    void showsAMessageIfTheNetworkGoesDown() {
        wireMock.stubFor(get(urlPathEqualTo("/api/products")).willReturn(aResponse().withFault(Fault.CONNECTION_RESET_BY_PEER)));
        openThroughWireMock("/products.html");
        wait.until(textToBePresentInElementLocated(ALERT, ERROR_MESSAGE));
    }
}

package academy.level3.m3_6_mocking;

import static com.github.tomakehurst.wiremock.client.WireMock.aResponse;
import static com.github.tomakehurst.wiremock.client.WireMock.any;
import static com.github.tomakehurst.wiremock.client.WireMock.anyUrl;
import static com.github.tomakehurst.wiremock.client.WireMock.get;
import static com.github.tomakehurst.wiremock.client.WireMock.okJson;
import static com.github.tomakehurst.wiremock.client.WireMock.urlPathEqualTo;
import static com.github.tomakehurst.wiremock.core.WireMockConfiguration.options;
import static academy.support.Unsolved.unsolved;
import static io.restassured.RestAssured.given;
import static org.openqa.selenium.support.ui.ExpectedConditions.invisibilityOfElementLocated;
import static org.openqa.selenium.support.ui.ExpectedConditions.numberOfElementsToBe;
import static org.openqa.selenium.support.ui.ExpectedConditions.textToBe;
import static org.openqa.selenium.support.ui.ExpectedConditions.textToBePresentInElementLocated;
import static org.openqa.selenium.support.ui.ExpectedConditions.visibilityOfElementLocated;

import academy.framework.clients.ApiClient;
import academy.support.StoreServer;
import academy.support.UiTest;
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

// M3.6 Lab: simulate the backend with WireMock (Selenium + Java track)
// Selenium cannot change the browser's requests by itself, so the browser talks to a WireMock server
// that stands between it and the store. By default WireMock forwards everything to the store
// (already set up below). Each test adds a stub for GET /api/products that wins over the default:
//   wireMock.stubFor(get(urlPathEqualTo("/api/products")).willReturn(aResponse().withStatus(500)));
// Then open the page with openThroughWireMock("/products.html").
//   mvn test -Dtest='academy/level3/m3_6_mocking/**'
//
// Remember: a mock tests how the interface REACTS. It does not test that the backend works.
// That is why, besides these tests, you keep at least one end-to-end test without mocks.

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
        unsolved("stub GET /api/products with status 500; open /products.html and check that the alert says \"We could not load the products\"");
    }

    @Test
    void showsTheProductsTheApiReturns() {
        unsolved("answer with okJson(...) a single product { id: 99, name: \"Simulated product\", price: 10, category: \"home\" }; "
                + "check that there is 1 article and its heading says \"Simulated product\"");
    }

    @Test
    void changesTheRealResponse() {
        unsolved("get the real products from the store with REST Assured, change the price of product 1 to 1, "
                + "answer with that list (okJson) and check that product 1 shows \"$1 MXN\"");
    }

    @Test
    void showsLoadingWhileTheApiIsSlow() {
        unsolved("proxy /api/products to the store with withFixedDelay(1500); check that \"Loading products...\" is visible "
                + "and then disappears when the 6 products arrive");
    }

    @Test
    void showsAMessageIfTheNetworkGoesDown() {
        unsolved("answer withFault(Fault.CONNECTION_RESET_BY_PEER) and check the same error message");
    }
}

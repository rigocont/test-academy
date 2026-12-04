package academy.framework;

import academy.framework.clients.ApiClient;
import academy.framework.clients.OrdersClient;
import academy.framework.pages.CartPage;
import academy.framework.pages.CheckoutPage;
import academy.framework.pages.LoginPage;
import academy.framework.pages.OrdersPage;
import academy.framework.pages.ProductsPage;
import academy.framework.support.Browser;
import academy.support.StoreServer;
import io.restassured.RestAssured;
import java.time.Duration;
import java.util.Optional;
import java.util.Set;
import org.junit.jupiter.api.extension.AfterEachCallback;
import org.junit.jupiter.api.extension.BeforeAllCallback;
import org.junit.jupiter.api.extension.ExtensionContext;
import org.junit.jupiter.api.extension.ParameterContext;
import org.junit.jupiter.api.extension.ParameterResolver;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.support.ui.WebDriverWait;

/**
 * The framework's fixtures, as a JUnit 5 extension. Already complete: what each fixture DOES is in
 * {@link Fixtures}, which you complete in M2.3 and M2.14.
 *
 * <p>A test class adds {@code @ExtendWith(StoreExtension.class)} and asks for what it needs as
 * parameters:
 *
 * <pre>
 *   &#64;Test
 *   void addToCart(ProductsPage productsPage, CartPage cartPage) { ... }
 * </pre>
 *
 * <p>Within one test every parameter shares the same browser and the same token. The browser is only
 * opened if the test asks for a page, and it is closed after the test.
 */
public class StoreExtension implements BeforeAllCallback, ParameterResolver, AfterEachCallback {
    private static final Set<Class<?>> SUPPORTED = Set.of(
            WebDriver.class, WebDriverWait.class, LoginPage.class, ProductsPage.class, CartPage.class,
            CheckoutPage.class, OrdersClient.class, OrdersPage.class);
    private static final ExtensionContext.Namespace NAMESPACE = ExtensionContext.Namespace.create(StoreExtension.class);

    @Override
    public void beforeAll(ExtensionContext context) {
        StoreServer.ensureRunning();
        RestAssured.baseURI = StoreServer.BASE_URL;
    }

    @Override
    public boolean supportsParameter(ParameterContext parameter, ExtensionContext context) {
        return SUPPORTED.contains(parameter.getParameter().getType());
    }

    @Override
    public Object resolveParameter(ParameterContext parameter, ExtensionContext context) {
        Class<?> type = parameter.getParameter().getType();
        String user = user(context);
        if (type == WebDriver.class) return driver(context);
        if (type == WebDriverWait.class) return new WebDriverWait(driver(context), Duration.ofSeconds(5));
        if (type == LoginPage.class) return Fixtures.loginPage(driver(context));
        if (type == ProductsPage.class) return Fixtures.productsPage(driver(context), user);
        if (type == CartPage.class) return Fixtures.cartPage(driver(context));
        if (type == CheckoutPage.class) return Fixtures.checkoutPage(driver(context));
        if (type == OrdersClient.class) return Fixtures.orders(token(context, user));
        if (type == OrdersPage.class) return Fixtures.ordersPage(driver(context), user, token(context, user));
        throw new IllegalArgumentException("No fixture for " + type);
    }

    @Override
    public void afterEach(ExtensionContext context) {
        WebDriver driver = context.getStore(NAMESPACE).remove("driver", WebDriver.class);
        if (driver != null) driver.quit();
    }

    private static WebDriver driver(ExtensionContext context) {
        return context.getStore(NAMESPACE).getOrComputeIfAbsent("driver", key -> Browser.chrome(), WebDriver.class);
    }

    private static String token(ExtensionContext context, String user) {
        return context.getStore(NAMESPACE).getOrComputeIfAbsent("token", key -> ApiClient.getToken(user), String.class);
    }

    /** @UseUser on the method wins over @UseUser on the class (or an outer class). */
    private static String user(ExtensionContext context) {
        Optional<ExtensionContext> current = Optional.of(context);
        while (current.isPresent()) {
            ExtensionContext c = current.get();
            Optional<UseUser> found = c.getElement().map(e -> e.getAnnotation(UseUser.class));
            if (found.isPresent()) return found.get().value();
            current = c.getParent();
        }
        return "standard";
    }
}

package academy.level1.m1_8_organizing_tests;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertTrue;

import academy.support.Store;
import academy.support.UiTest;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Nested;
import org.junit.jupiter.api.Test;
import org.openqa.selenium.By;
import org.openqa.selenium.support.ui.ExpectedConditions;

@DisplayName("Checkout")
class OrganizingLabTest extends UiTest {
    private static final By ERROR = By.id("error");

    @BeforeEach
    void goToCheckout() {
        Store.logIn(driver);
        wait.until(ExpectedConditions.visibilityOfElementLocated(Store.product("Thermal mug")))
            .findElement(By.tagName("button")).click();
        driver.findElement(By.partialLinkText("Cart")).click();
        wait.until(ExpectedConditions.elementToBeClickable(By.id("checkout-link"))).click();
        wait.until(ExpectedConditions.titleIs("QA Store | Checkout"));
    }

    private void fillForm(String firstName, String lastName, String zip) {
        if (firstName != null) driver.findElement(By.name("firstName")).sendKeys(firstName);
        if (lastName != null) driver.findElement(By.name("lastName")).sendKeys(lastName);
        if (zip != null) driver.findElement(By.name("zip")).sendKeys(zip);
        driver.findElement(By.cssSelector("#checkout button[type=submit]")).click();
    }

    @Test
    @DisplayName("with valid data confirms the order and empties the cart")
    void validDataConfirmsTheOrder() {
        fillForm("Ana", "López", "06600");
        wait.until(ExpectedConditions.visibilityOfElementLocated(By.id("confirmation")));
        assertEquals("Thank you for your purchase!", driver.findElement(By.cssSelector("#confirmation h2")).getText());
        String orderNumber = driver.findElement(By.cssSelector("[data-testid=order-number]")).getText();
        assertTrue(orderNumber.matches("QA-\\d{6}"), "unexpected order number: " + orderNumber);
        wait.until(ExpectedConditions.textToBe(By.cssSelector("[data-testid=cart-count]"), "0"));
    }

    @Nested
    @DisplayName("form validations")
    class FormValidations {
        @Test
        @DisplayName("empty first name shows an error")
        void emptyFirstName() {
            fillForm(null, "López", "06600");
            wait.until(ExpectedConditions.textToBe(ERROR, "First name is required"));
        }

        @Test
        @DisplayName("empty last name shows an error")
        void emptyLastName() {
            fillForm("Ana", null, "06600");
            wait.until(ExpectedConditions.textToBe(ERROR, "Last name is required"));
        }

        @Test
        @DisplayName("4-digit zip code shows an error")
        void fourDigitZip() {
            fillForm("Ana", "López", "0660");
            wait.until(ExpectedConditions.textToBe(ERROR, "Zip code must have 5 digits"));
        }
    }
}

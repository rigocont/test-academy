package academy.level1.m1_8_organizing_tests;

import static academy.support.Unsolved.unsolved;

import academy.support.Store;
import academy.support.UiTest;
import org.junit.jupiter.api.Test;
import org.openqa.selenium.By;
import org.openqa.selenium.support.ui.ExpectedConditions;

// M1.8 Organizing tests (Selenium + Java track)
// This checkout suite works, but it is messy: the same setup is repeated
// in every test and the names do not say what they check.
//
// Your task:
//   1. Move the repeated setup to a @BeforeEach method.
//   2. Move the form validations to a @Nested inner class.
//   3. Give each test a @DisplayName that says what it expects ("4-digit zip code shows an error").
//   4. Write a helper fillForm(firstName, lastName, zip) to stop repeating sendKeys.
//   5. Add the missing test: empty last name.
//   mvn test -Dtest='academy/level1/m1_8_organizing_tests/**'

class OrganizingLabTest extends UiTest {

    private void goToCheckout() {
        Store.logIn(driver);
        wait.until(ExpectedConditions.visibilityOfElementLocated(Store.product("Thermal mug")))
            .findElement(By.tagName("button")).click();
        driver.findElement(By.partialLinkText("Cart")).click();
        wait.until(ExpectedConditions.elementToBeClickable(By.id("checkout-link"))).click();
        wait.until(ExpectedConditions.titleIs("QA Store | Checkout"));
    }

    @Test
    void test1() {
        goToCheckout();
        driver.findElement(By.name("firstName")).sendKeys("Ana");
        driver.findElement(By.name("lastName")).sendKeys("López");
        driver.findElement(By.name("zip")).sendKeys("06600");
        driver.findElement(By.cssSelector("#checkout button[type=submit]")).click();
        wait.until(ExpectedConditions.textToBe(By.tagName("h2"), "Thank you for your purchase!"));
    }

    @Test
    void test2() {
        goToCheckout();
        driver.findElement(By.name("lastName")).sendKeys("López");
        driver.findElement(By.name("zip")).sendKeys("06600");
        driver.findElement(By.cssSelector("#checkout button[type=submit]")).click();
        wait.until(ExpectedConditions.textToBe(By.id("error"), "First name is required"));
    }

    @Test
    void test3() {
        goToCheckout();
        driver.findElement(By.name("firstName")).sendKeys("Ana");
        driver.findElement(By.name("lastName")).sendKeys("López");
        driver.findElement(By.name("zip")).sendKeys("0660");
        driver.findElement(By.cssSelector("#checkout button[type=submit]")).click();
        wait.until(ExpectedConditions.textToBe(By.id("error"), "Zip code must have 5 digits"));
    }

    @Test
    void test4() {
        unsolved("reorganize this file following the instructions above and add the empty last name test");
    }
}

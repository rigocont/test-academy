package academy.level1.m1_2_anatomy_of_a_test;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertFalse;

import academy.support.UiTest;
import org.junit.jupiter.api.Test;
import org.openqa.selenium.By;
import org.openqa.selenium.support.ui.ExpectedConditions;

class AnatomyLabTest extends UiTest {

    private void logIn(String username, String password) {
        open("/");
        driver.findElement(By.name("username")).sendKeys(username);
        driver.findElement(By.name("password")).sendKeys(password);
        driver.findElement(By.cssSelector("button[type=submit]")).click();
    }

    @Test
    void successfulLoginGoesToProducts() {
        logIn("standard", "secret123");
        wait.until(ExpectedConditions.urlContains("products"));
        assertEquals("standard", driver.findElement(By.cssSelector("[data-testid=current-user]")).getText());
    }

    @Test
    void lockedUserSeesAnErrorMessage() {
        logIn("locked", "secret123");
        wait.until(ExpectedConditions.textToBe(By.id("error"), "This user is locked"));
        assertFalse(driver.getCurrentUrl().contains("products"));
    }

    @Test
    void wrongPasswordShowsAnErrorMessage() {
        logIn("standard", "wrong");
        wait.until(ExpectedConditions.textToBe(By.id("error"), "Invalid username or password"));
    }

    @Test
    void emptyFieldsShowThatTheyAreRequired() {
        open("/");
        driver.findElement(By.cssSelector("button[type=submit]")).click();
        assertEquals("Username and password are required", driver.findElement(By.id("error")).getText());
    }

    @Test
    void loggingOutGoesBackToLogin() {
        logIn("standard", "secret123");
        wait.until(ExpectedConditions.elementToBeClickable(By.id("log-out"))).click();
        wait.until(ExpectedConditions.textToBe(By.tagName("h1"), "Sign in"));
    }
}

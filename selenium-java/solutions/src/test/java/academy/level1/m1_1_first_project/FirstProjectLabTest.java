package academy.level1.m1_1_first_project;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertTrue;

import academy.support.UiTest;
import org.junit.jupiter.api.Test;
import org.openqa.selenium.By;
import org.openqa.selenium.support.ui.ExpectedConditions;

class FirstProjectLabTest extends UiTest {

    @Test
    void theLoginPageOpens() {
        open("/");
        assertEquals("QA Store | Sign in", driver.getTitle());
    }

    @Test
    void theLoginPageShowsTheForm() {
        open("/");
        assertEquals("Sign in", driver.findElement(By.tagName("h1")).getText());
        assertTrue(driver.findElement(By.name("username")).isDisplayed());
        assertTrue(driver.findElement(By.name("password")).isDisplayed());
    }

    @Test
    void todoTheProductsPageWithoutASessionGoesBackToLogin() {
        open("/products.html");
        wait.until(ExpectedConditions.urlMatches("/$"));
        assertTrue(driver.getCurrentUrl().endsWith("/"));
    }
}

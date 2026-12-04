package academy.level1.m1_1_first_project;

import static academy.support.Unsolved.unsolved;
import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertTrue;

import academy.support.UiTest;
import org.junit.jupiter.api.Test;
import org.openqa.selenium.By;

// M1.1 First automation project (Selenium + Java track)
// The first two tests are already done: run them and read them carefully.
//   mvn test -Dtest='academy/level1/m1_1_first_project/**'
//   HEADED=true mvn test -Dtest='academy/level1/m1_1_first_project/**'    (to see the browser)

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
        unsolved("go to /products.html without logging in and check that the URL ends in \"/\"");
    }
}

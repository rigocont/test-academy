package academy.level1.m1_2_anatomy_of_a_test;

import static academy.support.Unsolved.unsolved;
import static org.junit.jupiter.api.Assertions.assertEquals;

import academy.support.UiTest;
import org.junit.jupiter.api.Test;
import org.openqa.selenium.By;
import org.openqa.selenium.support.ui.ExpectedConditions;

// M1.2 Anatomy of a test (Selenium + Java track)
// Automate these login test cases. Use the Arrange-Act-Assert structure:
//   Arrange: go to the page.   Act: fill in and submit.   Assert: check the result.
// Users: standard, locked, slow. Password: secret123.
// The error message is the element with id "error".
//   mvn test -Dtest='academy/level1/m1_2_anatomy_of_a_test/**'

class AnatomyLabTest extends UiTest {

    @Test
    void successfulLoginGoesToProducts() {
        // Arrange
        open("/");
        // Act
        driver.findElement(By.name("username")).sendKeys("standard");
        driver.findElement(By.name("password")).sendKeys("secret123");
        driver.findElement(By.cssSelector("button[type=submit]")).click();
        // Assert
        wait.until(ExpectedConditions.urlContains("products"));
        assertEquals("standard", driver.findElement(By.cssSelector("[data-testid=current-user]")).getText());
    }

    @Test
    void lockedUserSeesAnErrorMessage() {
        unsolved("log in with \"locked\" and check the message \"This user is locked\"");
    }

    @Test
    void wrongPasswordShowsAnErrorMessage() {
        unsolved("use a wrong password and check \"Invalid username or password\"");
    }

    @Test
    void emptyFieldsShowThatTheyAreRequired() {
        unsolved("click Log in without filling anything and check \"Username and password are required\"");
    }

    @Test
    void loggingOutGoesBackToLogin() {
        unsolved("log in, click \"Log out\" (id log-out) and check that you are back at login");
    }
}

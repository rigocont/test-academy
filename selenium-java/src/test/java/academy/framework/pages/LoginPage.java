package academy.framework.pages;

import static academy.support.Unsolved.unsolved;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

// M2.2: complete this Page Object. The tests in level2/m2_2_page_object_model guide you.
// Locators are returned as By, so the test can wait on them:
//   wait.until(ExpectedConditions.textToBe(login.errorMessage(), "This user is locked"));

public class LoginPage extends BasePage {
    /** Password of every user in the practice store. */
    public static final String PASSWORD = "secret123";

    public LoginPage(WebDriver driver) {
        super(driver);
    }

    @Override
    public String path() {
        return "/";
    }

    /** The form's error message (the element with role="alert", id "error"). */
    public By errorMessage() {
        return unsolved("LoginPage.errorMessage");
    }

    /** Logs in with the common password. */
    public void logIn(String username) {
        logIn(username, PASSWORD);
    }

    /** Fills in username and password and clicks "Log in". Does not check the result. */
    public void logIn(String username, String password) {
        unsolved("LoginPage.logIn");
    }

    /** Logs in and waits to reach the products page. */
    public void logInAs(String username) {
        unsolved("LoginPage.logInAs");
    }
}

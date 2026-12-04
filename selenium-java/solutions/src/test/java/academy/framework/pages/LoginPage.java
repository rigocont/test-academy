package academy.framework.pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;

public class LoginPage extends BasePage {
    public static final String PASSWORD = "secret123";

    public LoginPage(WebDriver driver) {
        super(driver);
    }

    @Override
    public String path() {
        return "/";
    }

    public By errorMessage() {
        return By.id("error");
    }

    public void logIn(String username) {
        logIn(username, PASSWORD);
    }

    public void logIn(String username, String password) {
        driver.findElement(By.name("username")).sendKeys(username);
        driver.findElement(By.name("password")).sendKeys(password);
        driver.findElement(By.cssSelector("#login button[type='submit']")).click();
    }

    public void logInAs(String username) {
        logIn(username);
        wait.until(ExpectedConditions.urlContains("products"));
    }
}

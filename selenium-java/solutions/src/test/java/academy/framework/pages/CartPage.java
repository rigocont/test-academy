package academy.framework.pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;

public class CartPage extends BasePage {
    private static final String TABLE = "//table[@aria-label='Products in the cart']";

    public CartPage(WebDriver driver) {
        super(driver);
    }

    @Override
    public String path() {
        return "/cart.html";
    }

    public By rows() {
        return By.xpath(TABLE + "/tbody/tr");
    }

    public By row(String name) {
        return By.xpath(TABLE + "/tbody/tr[td[1][normalize-space()='" + name + "']]");
    }

    public By total() {
        return By.cssSelector("[data-testid='total']");
    }

    public By emptyMessage() {
        return By.id("empty");
    }

    public void remove(String name) {
        wait.until(ExpectedConditions.visibilityOfElementLocated(row(name)))
                .findElement(By.tagName("button")).click();
    }

    public void checkout() {
        wait.until(ExpectedConditions.elementToBeClickable(By.linkText("Checkout"))).click();
    }
}

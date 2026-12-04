package academy.framework.pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;

public class CheckoutPage extends BasePage {

    /** Shipping data. A null field is left as it is. */
    public record ShippingData(String firstName, String lastName, String zip) {
        public static ShippingData zipOnly(String zip) {
            return new ShippingData(null, null, zip);
        }
    }

    public CheckoutPage(WebDriver driver) {
        super(driver);
    }

    @Override
    public String path() {
        return "/checkout.html";
    }

    public By error() {
        return By.id("error");
    }

    public By confirmation() {
        return By.xpath("//h2[normalize-space()='Thank you for your purchase!']");
    }

    public By orderNumber() {
        return By.cssSelector("[data-testid='order-number']");
    }

    public void placeOrder(ShippingData data) {
        type(By.name("firstName"), data.firstName());
        type(By.name("lastName"), data.lastName());
        type(By.name("zip"), data.zip());
        driver.findElement(By.cssSelector("#checkout button[type='submit']")).click();
    }

    private void type(By field, String value) {
        if (value == null) return;
        WebElement input = wait.until(ExpectedConditions.visibilityOfElementLocated(field));
        input.clear();
        input.sendKeys(value);
    }
}

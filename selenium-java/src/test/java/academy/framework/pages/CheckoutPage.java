package academy.framework.pages;

import static academy.support.Unsolved.unsolved;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

// M2.2: complete this Page Object.

public class CheckoutPage extends BasePage {

    /** Shipping data. A null field is left as it is. Already complete. */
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

    /** The form's error message (role="alert"). */
    public By error() {
        return unsolved("CheckoutPage.error");
    }

    /** The heading "Thank you for your purchase!". */
    public By confirmation() {
        return unsolved("CheckoutPage.confirmation");
    }

    /** The order number (data-testid "order-number"). */
    public By orderNumber() {
        return unsolved("CheckoutPage.orderNumber");
    }

    /** Fills in only the non-null fields (clear() first) and clicks "Place order". */
    public void placeOrder(ShippingData data) {
        unsolved("CheckoutPage.placeOrder");
    }
}

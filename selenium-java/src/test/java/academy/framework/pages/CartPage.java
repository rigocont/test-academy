package academy.framework.pages;

import static academy.support.Unsolved.unsolved;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

// M2.2: complete this Page Object.

public class CartPage extends BasePage {

    public CartPage(WebDriver driver) {
        super(driver);
    }

    @Override
    public String path() {
        return "/cart.html";
    }

    /** The rows of the table "Products in the cart" (only tbody). */
    public By rows() {
        return unsolved("CartPage.rows");
    }

    /** The row whose first cell is exactly `name`. Tip: XPath tr[td[1][normalize-space()='...']]. */
    public By row(String name) {
        return unsolved("CartPage.row");
    }

    /** The total (data-testid "total"). */
    public By total() {
        return unsolved("CartPage.total");
    }

    /** "Your cart is empty". */
    public By emptyMessage() {
        return unsolved("CartPage.emptyMessage");
    }

    /** Clicks "Remove" in that product's row. */
    public void remove(String name) {
        unsolved("CartPage.remove");
    }

    /** Clicks the "Checkout" link. */
    public void checkout() {
        unsolved("CartPage.checkout");
    }
}

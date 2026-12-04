package academy.framework.pages;

import static academy.support.Unsolved.unsolved;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

// M2.2: complete this Page Object.

public class ProductsPage extends BasePage {

    public ProductsPage(WebDriver driver) {
        super(driver);
    }

    @Override
    public String path() {
        return "/products.html";
    }

    /** All the product cards (article). */
    public By cards() {
        return unsolved("ProductsPage.cards");
    }

    /** The card whose heading is exactly `name`. */
    public By card(String name) {
        return unsolved("ProductsPage.card");
    }

    /** Waits until "Loading products..." disappears. */
    public void waitForLoad() {
        unsolved("ProductsPage.waitForLoad");
    }

    /** Adds each product to the cart. A name can be repeated. Tip: wait for the card first. */
    public void add(String... names) {
        unsolved("ProductsPage.add");
    }

    /** Types in "Search products". */
    public void search(String text) {
        unsolved("ProductsPage.search");
    }

    /** Chooses a category by its visible text, for example "Home" (Select class). */
    public void filterByCategory(String label) {
        unsolved("ProductsPage.filterByCategory");
    }
}

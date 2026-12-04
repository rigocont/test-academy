package academy.framework.pages;

import static academy.support.Unsolved.unsolved;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;

// M2.4: complete this Page Object. The tests in level2/m2_4_advanced_locators guide you.
// The table is drawn by JavaScript after an API call: a locator that is right
// can still find nothing if you look too early. Return By and let the test wait.

public class OrdersPage extends BasePage {
    public enum Column { ORDER("Order"), CUSTOMER("Customer"), STATUS("Status"), TOTAL("Total");

        final String header;

        Column(String header) {
            this.header = header;
        }
    }

    public OrdersPage(WebDriver driver) {
        super(driver);
    }

    @Override
    public String path() {
        return "/orders.html";
    }

    /** The table with aria-label "Orders". */
    public By table() {
        return unsolved("OrdersPage.table");
    }

    /** Its rows (only tbody). */
    public By rows() {
        return unsolved("OrdersPage.rows");
    }

    /** The row of order `id`. Careful: "#1" must not find "#12". */
    public By orderRow(int id) {
        return unsolved("OrdersPage.orderRow");
    }

    /**
     * The cell of that order in that column. Look up the column's position by its header text
     * (thead th), do not hard-code it: if someone adds a column, the test still works.
     */
    public By cell(int orderId, Column column) {
        return unsolved("OrdersPage.cell");
    }

    /** Every cell of a column, in all the visible rows. */
    public By columnCells(Column column) {
        return unsolved("OrdersPage.columnCells");
    }

    /**
     * Types in "Search customer". Each input event starts a request, and answers can arrive out of
     * order: set the value and fire ONE input event (JavascriptExecutor), and do it after the first
     * load has filled "Page X of Y".
     */
    public void searchCustomer(String text) {
        unsolved("OrdersPage.searchCustomer");
    }

    /** Chooses a status by its visible text, for example "Delivered". */
    public void filterByStatus(String label) {
        unsolved("OrdersPage.filterByStatus");
    }

    /** The text "Page X of Y". */
    public By currentPage() {
        return unsolved("OrdersPage.currentPage");
    }

    /** Clicks "Next". */
    public void nextPage() {
        unsolved("OrdersPage.nextPage");
    }

    /** The details dialog. */
    public By details() {
        return unsolved("OrdersPage.details");
    }

    /** Clicks "View details" for that order, waits for the dialog and returns it. */
    public WebElement viewDetails(int id) {
        return unsolved("OrdersPage.viewDetails");
    }
}

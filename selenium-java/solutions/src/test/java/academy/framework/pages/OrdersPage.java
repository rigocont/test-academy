package academy.framework.pages;

import java.util.List;
import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.Select;

public class OrdersPage extends BasePage {
    public enum Column { ORDER("Order"), CUSTOMER("Customer"), STATUS("Status"), TOTAL("Total");

        final String header;

        Column(String header) {
            this.header = header;
        }
    }

    private static final String TABLE = "//table[@aria-label='Orders']";

    public OrdersPage(WebDriver driver) {
        super(driver);
    }

    @Override
    public String path() {
        return "/orders.html";
    }

    public By table() {
        return By.xpath(TABLE);
    }

    public By rows() {
        return By.xpath(TABLE + "/tbody/tr");
    }

    public By orderRow(int id) {
        return By.xpath(TABLE + "/tbody/tr[td[1][normalize-space()='#" + id + "']]");
    }

    public By cell(int orderId, Column column) {
        return By.xpath(TABLE + "/tbody/tr[td[1][normalize-space()='#" + orderId + "']]/td[" + position(column) + "]");
    }

    public By columnCells(Column column) {
        return By.xpath(TABLE + "/tbody/tr/td[" + position(column) + "]");
    }

    /** The column's position (from 1, as XPath counts) looked up by its header text. */
    private int position(Column column) {
        List<String> headers = wait.until(ExpectedConditions.presenceOfAllElementsLocatedBy(By.xpath(TABLE + "/thead//th")))
                .stream().map(WebElement::getText).map(String::trim).toList();
        int index = headers.indexOf(column.header);
        if (index == -1) throw new IllegalStateException("The table has no \"" + column.header + "\" column");
        return index + 1;
    }

    public void searchCustomer(String text) {
        waitForLoad();
        WebElement input = driver.findElement(By.id("customer"));
        // Like Playwright's fill(): set the whole value and send ONE input event.
        // sendKeys would send one event per letter and start one request per letter.
        ((JavascriptExecutor) driver).executeScript(
                "arguments[0].value = arguments[1]; arguments[0].dispatchEvent(new Event('input', { bubbles: true }));",
                input, text);
    }

    public void filterByStatus(String label) {
        waitForLoad();
        new Select(driver.findElement(By.id("status"))).selectByVisibleText(label);
    }

    public By currentPage() {
        return By.id("current-page");
    }

    public void nextPage() {
        driver.findElement(By.id("next")).click();
    }

    public By details() {
        return By.id("details");
    }

    public WebElement viewDetails(int id) {
        wait.until(ExpectedConditions.visibilityOfElementLocated(orderRow(id)))
                .findElement(By.tagName("button")).click();
        return wait.until(ExpectedConditions.visibilityOfElementLocated(details()));
    }

    /** The first load fills "Page X of Y". Until then, a search could be overwritten by that first answer. */
    private void waitForLoad() {
        wait.until(ExpectedConditions.textMatches(currentPage(), java.util.regex.Pattern.compile("^Page \\d+ of \\d+$")));
    }
}

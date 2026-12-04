package academy.framework.pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.Select;

public class ProductsPage extends BasePage {

    public ProductsPage(WebDriver driver) {
        super(driver);
    }

    @Override
    public String path() {
        return "/products.html";
    }

    public By cards() {
        return By.tagName("article");
    }

    public By card(String name) {
        return By.xpath("//article[h2[normalize-space()='" + name + "']]");
    }

    public void waitForLoad() {
        wait.until(ExpectedConditions.invisibilityOfElementLocated(By.id("loading")));
    }

    public void add(String... names) {
        for (String name : names) {
            // No button text: after the first click it says "Added".
            WebElement card = wait.until(ExpectedConditions.visibilityOfElementLocated(card(name)));
            card.findElement(By.tagName("button")).click();
        }
    }

    public void search(String text) {
        WebElement search = driver.findElement(By.id("search"));
        search.clear();
        search.sendKeys(text);
    }

    public void filterByCategory(String label) {
        new Select(driver.findElement(By.id("category"))).selectByVisibleText(label);
    }
}

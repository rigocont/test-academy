package academy.level1.m1_3_locators;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertTrue;

import academy.support.Store;
import academy.support.UiTest;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.Select;

class LocatorsLabTest extends UiTest {

    @BeforeEach
    void logIn() {
        Store.logIn(driver);
        wait.until(ExpectedConditions.numberOfElementsToBe(By.tagName("article"), 6));
    }

    @Test
    void exampleFindAProductByItsNameAndAddIt() {
        WebElement mug = driver.findElement(Store.product("Thermal mug"));
        mug.findElement(By.tagName("button")).click();
        assertEquals("1", driver.findElement(By.cssSelector("[data-testid=cart-count]")).getText());
    }

    @Test
    void byIdSearchForAProduct() {
        driver.findElement(By.id("search")).sendKeys("keyboard");
        wait.until(ExpectedConditions.numberOfElementsToBe(By.tagName("article"), 1));
        assertEquals("Mechanical keyboard", driver.findElement(By.cssSelector("article h2")).getText());
    }

    @Test
    void searchInsideAnElementAddTheHeadphones() {
        WebElement button = driver.findElement(Store.product("Wireless headphones")).findElement(By.tagName("button"));
        button.click();
        assertEquals("Added", button.getText());
    }

    @Test
    void selectClassFilterByCategory() {
        new Select(driver.findElement(By.id("category"))).selectByVisibleText("Electronics");
        wait.until(ExpectedConditions.numberOfElementsToBe(By.tagName("article"), 2));
    }

    @Test
    void byIdNoResultsMessage() {
        driver.findElement(By.id("search")).sendKeys("bicycle");
        assertTrue(wait.until(ExpectedConditions.visibilityOfElementLocated(By.id("no-results"))).isDisplayed());
    }

    @Test
    void cssAndXpathTheSameElementInTwoWays() {
        assertTrue(driver.findElement(By.cssSelector("[data-testid=product-1] .price")).getText().contains("$899"));
        assertTrue(driver.findElement(By.xpath("//article[h2='Travel backpack']/p[@class='price']")).getText().contains("$899"));
    }

    @Test
    void rewriteAFragileLocator() {
        driver.findElement(Store.product("Thermal mug")).findElement(By.tagName("button")).click();
        assertEquals("1", driver.findElement(By.cssSelector("[data-testid=cart-count]")).getText());
    }
}

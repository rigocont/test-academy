package academy.level1.m1_3_locators;

import static academy.support.Unsolved.unsolved;
import static org.junit.jupiter.api.Assertions.assertEquals;

import academy.support.Store;
import academy.support.UiTest;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;

// M1.3 Locators (Selenium + Java track)
// Order of preference: By.id / By.name > data-testid (CSS) > other CSS > By.linkText > XPath.
// XPath is the only way to find an element by its visible text, so it is the right tool
// when the text IS what identifies the element (a product by its name).
//   mvn test -Dtest='academy/level1/m1_3_locators/**'

class LocatorsLabTest extends UiTest {

    @BeforeEach
    void logIn() {
        Store.logIn(driver);
        wait.until(ExpectedConditions.numberOfElementsToBe(By.tagName("article"), 6));
    }

    @Test
    void exampleFindAProductByItsNameAndAddIt() {
        // A product is an <article>. Store.product("Thermal mug") is an XPath that finds the article
        // whose heading is "Thermal mug"; we look for its button INSIDE it. That way we do not depend on the order.
        WebElement mug = driver.findElement(Store.product("Thermal mug"));
        mug.findElement(By.tagName("button")).click();
        assertEquals("1", driver.findElement(By.cssSelector("[data-testid=cart-count]")).getText());
    }

    @Test
    void byIdSearchForAProduct() {
        unsolved("type \"keyboard\" in the search box (id search) and check that only 1 article is left");
    }

    @Test
    void searchInsideAnElementAddTheHeadphones() {
        unsolved("add \"Wireless headphones\" as in the example and check that its button says \"Added\"");
    }

    @Test
    void selectClassFilterByCategory() {
        unsolved("pick \"Electronics\" in the category list (id category) with new Select(...) and check that there are 2 articles");
    }

    @Test
    void byIdNoResultsMessage() {
        unsolved("search for \"bicycle\" and check that the element with id no-results is displayed");
    }

    @Test
    void cssAndXpathTheSameElementInTwoWays() {
        // Sometimes there is no other option, which is why you need to be able to read them.
        unsolved("check the backpack price with a CSS locator and then with an XPath one. Both must contain \"$899\"");
    }

    @Test
    void rewriteAFragileLocator() {
        // This locator depends on the order and structure of the HTML: it breaks if the design changes.
        // driver.findElement(By.cssSelector("ul > li:nth-child(4) > article > button")).click();
        unsolved("rewrite the line above with Store.product(...) to add the Thermal mug");
    }
}

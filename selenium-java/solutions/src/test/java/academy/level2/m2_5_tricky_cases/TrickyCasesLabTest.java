package academy.level2.m2_5_tricky_cases;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertTrue;
import static org.openqa.selenium.support.ui.ExpectedConditions.alertIsPresent;
import static org.openqa.selenium.support.ui.ExpectedConditions.frameToBeAvailableAndSwitchToIt;
import static org.openqa.selenium.support.ui.ExpectedConditions.numberOfWindowsToBe;
import static org.openqa.selenium.support.ui.ExpectedConditions.textToBe;
import static org.openqa.selenium.support.ui.ExpectedConditions.textToBePresentInElementLocated;
import static org.openqa.selenium.support.ui.ExpectedConditions.titleIs;

import academy.framework.components.Header;
import academy.framework.components.Header.Section;
import academy.framework.support.Browser;
import academy.support.Store;
import academy.support.StoreServer;
import java.nio.file.Files;
import java.nio.file.Path;
import java.time.Duration;
import java.util.List;
import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.BeforeAll;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.io.TempDir;
import org.openqa.selenium.Alert;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.support.ui.WebDriverWait;

class TrickyCasesLabTest {

    private static final Path CSV = Path.of("src/test/resources/data/products.csv");
    private static final By RESULT = By.id("dialog-result");

    @TempDir
    Path downloads;

    private WebDriver driver;
    private WebDriverWait wait;

    @BeforeAll
    static void startStore() {
        StoreServer.ensureRunning();
    }

    @BeforeEach
    void goToTools() {
        // This lab opens its own browser: it needs a download folder (Browser.chrome(downloads)).
        driver = Browser.chrome(downloads);
        wait = new WebDriverWait(driver, Duration.ofSeconds(5));
        Store.logIn(driver);
        new Header(driver).goTo(Section.TOOLS);
    }

    @AfterEach
    void closeBrowser() {
        if (driver != null) driver.quit();
    }

    @Test
    void exampleAcceptAnAlert() {
        // Selenium does not close dialogs by itself: while one is open, any other command fails
        // with UnhandledAlertException. Wait for it, check it and accept or dismiss it.
        driver.findElement(By.id("alert")).click();
        Alert alert = wait.until(alertIsPresent());
        assertEquals("This is a test alert", alert.getText());
        alert.accept();
        wait.until(textToBe(RESULT, "Alert closed"));
    }


    @Test
    void confirmAcceptingEmptiesTheCart() {
        driver.findElement(By.id("confirm")).click();
        wait.until(alertIsPresent()).accept();
        wait.until(textToBe(RESULT, "Cart emptied"));
    }

    @Test
    void confirmCancellingKeepsTheCart() {
        driver.findElement(By.id("confirm")).click();
        wait.until(alertIsPresent()).dismiss();
        wait.until(textToBe(RESULT, "Cart kept"));
    }

    @Test
    void promptTypeAValue() {
        driver.findElement(By.id("rename")).click();
        Alert prompt = wait.until(alertIsPresent());
        assertEquals("New list name", prompt.getText());
        prompt.sendKeys("Gifts");
        prompt.accept();
        wait.until(textToBe(RESULT, "List renamed to \"Gifts\""));
    }

    @Test
    void newTabTheManual() {
        String original = driver.getWindowHandle();
        driver.findElement(By.linkText("Open user manual")).click();
        wait.until(numberOfWindowsToBe(2));
        String manual = driver.getWindowHandles().stream().filter(h -> !h.equals(original)).findFirst().orElseThrow();
        driver.switchTo().window(manual);
        wait.until(titleIs("QA Store | User manual"));
        wait.until(textToBePresentInElementLocated(By.tagName("body"), "Manual version: 2.1"));
        driver.close();
        driver.switchTo().window(original);
    }

    @Test
    void iframeSendAQuestionToSupport() {
        wait.until(frameToBeAvailableAndSwitchToIt(By.cssSelector("iframe[title='Support']")));
        driver.findElement(By.name("question")).sendKeys("Hello");
        driver.findElement(By.cssSelector("button[type='submit']")).click();
        wait.until(textToBePresentInElementLocated(By.id("response"), "We received your question: \"Hello\""));
        driver.switchTo().defaultContent();
    }

    @Test
    void uploadAFile() {
        driver.findElement(By.id("file")).sendKeys(CSV.toAbsolutePath().toString());
        wait.until(textToBe(By.id("file-result"), "products.csv: 6 products loaded"));
    }

    @Test
    void downloadAFile() throws Exception {
        driver.findElement(By.id("download")).click();
        Path file = downloads.resolve("inventory.csv");
        // While Chrome downloads it, the file is called inventory.csv.crdownload.
        wait.until(d -> Files.exists(file));
        List<String> lines = Files.readAllLines(file);
        assertEquals(7, lines.size());
        assertTrue(lines.contains("4,Thermal mug,249,home"), lines.toString());
    }
}

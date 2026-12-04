package academy.level2.m2_5_tricky_cases;

import static academy.support.Unsolved.unsolved;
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

// M2.5 Synchronization and tricky cases (Selenium + Java track)
// Browser dialogs, new tabs, iframes, uploading and downloading files.
// Everything is on the store's Tools page.
//   driver.switchTo().alert()  /  wait.until(alertIsPresent())     dialogs
//   driver.getWindowHandles() and driver.switchTo().window(handle)   tabs
//   driver.switchTo().frame(...) and driver.switchTo().defaultContent()   iframes
//   sendKeys(absolute path) on an <input type="file">                upload
//   Browser.chrome(downloads) saves downloads in a folder you choose  download
//   mvn test -Dtest='academy/level2/m2_5_tricky_cases/**'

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
        unsolved("click \"Empty cart\", accept the confirm and check \"Cart emptied\"");
    }

    @Test
    void confirmCancellingKeepsTheCart() {
        unsolved("dismiss() the confirm and check \"Cart kept\"");
    }

    @Test
    void promptTypeAValue() {
        unsolved("answer the \"Rename list\" prompt with sendKeys(\"Gifts\") + accept() and check \"List renamed to \\\"Gifts\\\"\"");
    }

    @Test
    void newTabTheManual() {
        unsolved("click \"Open user manual\", wait for 2 windows, switch to the new one and check the title and \"Manual version: 2.1\"");
    }

    @Test
    void iframeSendAQuestionToSupport() {
        unsolved("switch to the iframe with title \"Support\", type \"Hello\", send it and check the response; then go back with defaultContent()");
    }

    @Test
    void uploadAFile() {
        unsolved("send the absolute path of CSV to the file input (#file) and check \"products.csv: 6 products loaded\"");
    }

    @Test
    void downloadAFile() {
        unsolved("click \"Download inventory\", wait until downloads/inventory.csv exists, and check it has 7 lines and \"4,Thermal mug,249,home\"");
    }
}

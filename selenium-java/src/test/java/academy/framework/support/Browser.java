package academy.framework.support;

import java.nio.file.Path;
import java.util.Map;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;

/**
 * Creates the browser for the framework. Already complete.
 *
 * <p>The same options as {@code academy.support.UiTest} from Level 1, now in one place that every
 * test and extension reuses. Environment variables: HEADED=true shows the browser, CHROME_BIN points to
 * another Chrome or Chromium binary.
 */
public final class Browser {
    private Browser() {}

    public static WebDriver chrome() {
        return chrome(null);
    }

    /** A Chrome that saves downloads in {@code downloads} without asking (M2.5). */
    public static WebDriver chrome(Path downloads) {
        ChromeOptions options = new ChromeOptions();
        if (!"true".equals(System.getenv("HEADED"))) options.addArguments("--headless=new");
        options.addArguments("--window-size=1280,900", "--no-sandbox", "--disable-dev-shm-usage");
        String binary = System.getenv("CHROME_BIN");
        if (binary != null && !binary.isBlank()) options.setBinary(binary);
        if (downloads != null) {
            options.setExperimentalOption("prefs", Map.of(
                    "download.default_directory", downloads.toAbsolutePath().toString(),
                    "download.prompt_for_download", false));
        }
        return new ChromeDriver(options);
    }
}

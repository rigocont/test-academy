package academy.support;

import java.io.File;
import java.net.URI;
import java.net.http.HttpClient;
import java.net.http.HttpRequest;
import java.net.http.HttpResponse;
import java.time.Duration;

/**
 * Starts the practice store (app/server.mjs, needs Node.js) if it is not already running,
 * the same way Playwright's webServer option does in the other track.
 * Already complete: you do not need to change it.
 */
public final class StoreServer {
    public static final int PORT = Integer.parseInt(System.getenv().getOrDefault("PORT", "3000"));
    public static final String BASE_URL = "http://localhost:" + PORT;

    private static Process process;

    private StoreServer() {}

    public static synchronized void ensureRunning() {
        if (isUp()) return;
        File repoRoot = new File(System.getProperty("user.dir")).getParentFile();
        try {
            ProcessBuilder builder = new ProcessBuilder("node", "app/server.mjs")
                    .directory(repoRoot)
                    .redirectErrorStream(true)
                    .redirectOutput(ProcessBuilder.Redirect.DISCARD);
            builder.environment().put("PORT", String.valueOf(PORT));
            process = builder.start();
            Runtime.getRuntime().addShutdownHook(new Thread(() -> process.destroy()));
        } catch (Exception e) {
            throw new IllegalStateException("Could not start the practice store. Is Node.js installed?", e);
        }
        long deadline = System.currentTimeMillis() + 15_000;
        while (System.currentTimeMillis() < deadline) {
            if (isUp()) return;
            sleep(200);
        }
        throw new IllegalStateException("The practice store did not answer on " + BASE_URL + "/health");
    }

    private static boolean isUp() {
        try {
            HttpResponse<Void> response = HttpClient.newBuilder().connectTimeout(Duration.ofSeconds(1)).build()
                    .send(HttpRequest.newBuilder(URI.create(BASE_URL + "/health")).build(), HttpResponse.BodyHandlers.discarding());
            return response.statusCode() == 200;
        } catch (Exception e) {
            return false;
        }
    }

    private static void sleep(long ms) {
        try {
            Thread.sleep(ms);
        } catch (InterruptedException e) {
            Thread.currentThread().interrupt();
        }
    }
}

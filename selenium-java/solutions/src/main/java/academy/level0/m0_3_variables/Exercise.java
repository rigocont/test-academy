package academy.level0.m0_3_variables;

public class Exercise {
    public static String testUser = "standard";
    public static int port = 3000;
    public static boolean headlessMode = true;
    public static String baseUrl = "http://localhost:" + port;
    static final int TIMEOUT_SECONDS = 30;
    public static int timeoutMs = TIMEOUT_SECONDS * 1000;
    public static String message = String.format("Testing as %s on %s", testUser, baseUrl);
}

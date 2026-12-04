package academy.support;

/**
 * Marks a lab test or a framework method you have not solved yet. Delete the call when you write
 * your code. It returns any type, so a method that must return something can do
 * {@code return unsolved("...");}
 */
public final class Unsolved {
    private Unsolved() {}

    public static <T> T unsolved(String instruction) {
        throw new AssertionError("Unsolved: " + instruction);
    }
}

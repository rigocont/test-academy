package academy.support;

/** Marks a lab test you have not solved yet. Delete the call when you write your code. */
public final class Unsolved {
    private Unsolved() {}

    public static void unsolved(String instruction) {
        throw new AssertionError("Unsolved: " + instruction);
    }
}

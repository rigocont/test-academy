package academy.level0.m0_7_classes;

/**
 * 6. Challenge: complete the User class.
 *    - The constructor receives name and password and stores them.
 *    - locked starts as false.
 *    - canLogIn(password) is true only if the user is not locked and the password matches.
 */
public class User {
    private final String name;
    private final String password;
    private boolean locked = false;

    public User(String name, String password) {
        // TODO: store both values in the fields (this.name = name; ...)
        this.name = null;
        this.password = null;
    }

    public String getName() {
        return name;
    }

    public boolean isLocked() {
        return locked;
    }

    public void lock() {
        // TODO
    }

    public boolean canLogIn(String password) {
        // TODO
        return false;
    }
}

package academy.level0.m0_7_classes;

public class User {
    private final String name;
    private final String password;
    private boolean locked = false;

    public User(String name, String password) {
        this.name = name;
        this.password = password;
    }

    public String getName() {
        return name;
    }

    public boolean isLocked() {
        return locked;
    }

    public void lock() {
        locked = true;
    }

    public boolean canLogIn(String password) {
        return !locked && this.password.equals(password);
    }
}

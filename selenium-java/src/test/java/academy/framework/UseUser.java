package academy.framework;

import java.lang.annotation.ElementType;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;
import java.lang.annotation.Target;

/**
 * Changes the user the fixtures log in with (by default "standard"). Put it on a test method or on a
 * whole class: {@code @UseUser("admin")}. The Java version of Playwright's test.use({ user }).
 */
@Retention(RetentionPolicy.RUNTIME)
@Target({ElementType.METHOD, ElementType.TYPE})
public @interface UseUser {
    String value();
}

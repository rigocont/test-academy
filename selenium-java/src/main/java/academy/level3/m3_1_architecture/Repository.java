package academy.level3.m3_1_architecture;

import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.Optional;

/**
 * 3. Generic abstract class: an in-memory repository for test data.
 *    T is the entity type; all of them have an id (T extends HasId).
 *    Subclasses define validate(). save() calls validate() and, if it returns an error message,
 *    throws IllegalArgumentException with that message (and does not save).
 */
public abstract class Repository<T extends HasId> {
    protected final Map<Integer, T> items = new LinkedHashMap<>();

    /** Returns null if the item is valid, or the error message. */
    protected abstract String validate(T item);

    public void save(T item) {
        // TODO
    }

    public Optional<T> get(int id) {
        // TODO
        return Optional.empty();
    }

    public List<T> all() {
        // TODO
        return List.of();
    }
}

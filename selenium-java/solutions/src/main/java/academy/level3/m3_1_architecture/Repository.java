package academy.level3.m3_1_architecture;

import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.Optional;

public abstract class Repository<T extends HasId> {
    protected final Map<Integer, T> items = new LinkedHashMap<>();

    protected abstract String validate(T item);

    public void save(T item) {
        String error = validate(item);
        if (error != null) throw new IllegalArgumentException(error);
        items.put(item.id(), item);
    }

    public Optional<T> get(int id) {
        return Optional.ofNullable(items.get(id));
    }

    public List<T> all() {
        return List.copyOf(items.values());
    }
}

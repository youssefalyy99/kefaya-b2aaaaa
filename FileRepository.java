package finalproject;

import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

/**
 * Saves items as text: one line per item, fields separated by '|'.
 * Each concrete repository says how an item becomes a line (toLine)
 * and how a line becomes an item (fromLine).
 */
public abstract class FileRepository<T> implements Repository<T> {

    private DataStore store;
    private String fileName;
    private List<T> items;          // loaded once, kept in memory

    public FileRepository(DataStore store, String fileName) {
        this.store = store;
        this.fileName = fileName;
    }

    protected abstract String idOf(T item);

    protected abstract String toLine(T item);

    protected abstract T fromLine(String line);

    @Override
    public void save(T item) {
        List<T> updated = new ArrayList<>(getItems());
        String id = idOf(item);
        boolean replaced = false;
        for (int i = 0; i < updated.size(); i++) {
            if (idOf(updated.get(i)).equals(id)) {
                updated.set(i, item);
                replaced = true;
                break;
            }
        }
        if (!replaced) {
            updated.add(item);
        }
        persist(updated);            // if this fails, memory is left unchanged
        items = updated;
    }

    @Override
    public Optional<T> findById(String id) {
        for (T item : getItems()) {
            if (idOf(item).equals(id)) {
                return Optional.of(item);
            }
        }
        return Optional.empty();
    }

    @Override
    public List<T> findAll() {
        return new ArrayList<>(getItems());
    }

    @Override
    public void delete(String id) {
        List<T> updated = new ArrayList<>(getItems());
        updated.removeIf(item -> idOf(item).equals(id));
        persist(updated);
        items = updated;
    }

    private List<T> getItems() {
        if (items == null) {
            items = load();
        }
        return items;
    }

    private List<T> load() {
        String data = store.readAll(fileName);
        List<T> loaded = new ArrayList<>();
        if (data == null) {
            return loaded;
        }
        try {
            for (String line : data.split("\n")) {
                String clean = line.trim();
                if (!clean.isEmpty()) {
                    loaded.add(fromLine(clean));
                }
            }
        } catch (DataAccessException e) {
            throw e;
        } catch (RuntimeException e) {
            throw new DataAccessException("Data file is damaged: " + fileName, e);
        }
        return loaded;
    }

    private void persist(List<T> list) {
        StringBuilder sb = new StringBuilder();
        for (T item : list) {
            sb.append(toLine(item)).append("\n");
        }
        store.writeAll(fileName, sb.toString());
    }

    // ---- helpers for the concrete repositories ----

    /** Joins fields into one line. '|', '\' and new lines inside a field are escaped. */
    protected static String join(String... fields) {
        StringBuilder sb = new StringBuilder();
        for (int i = 0; i < fields.length; i++) {
            if (i > 0) {
                sb.append('|');
            }
            String field = (fields[i] == null) ? "" : fields[i];
            for (char c : field.toCharArray()) {
                switch (c) {
                    case '\\':
                        sb.append("\\\\");
                        break;
                    case '|':
                        sb.append("\\|");
                        break;
                    case '\n':
                        sb.append("\\n");
                        break;
                    case '\r':
                        break;
                    default:
                        sb.append(c);
                }
            }
        }
        return sb.toString();
    }

    /** Splits a line made by join() back into its fields. */
    protected static String[] split(String line) {
        List<String> fields = new ArrayList<>();
        StringBuilder current = new StringBuilder();
        for (int i = 0; i < line.length(); i++) {
            char c = line.charAt(i);
            if (c == '\\' && i + 1 < line.length()) {
                char next = line.charAt(++i);
                current.append(next == 'n' ? '\n' : next);
            } else if (c == '|') {
                fields.add(current.toString());
                current.setLength(0);
            } else {
                current.append(c);
            }
        }
        fields.add(current.toString());
        return fields.toArray(new String[0]);
    }
}
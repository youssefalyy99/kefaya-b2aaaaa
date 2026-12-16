package finalproject;

import java.time.format.DateTimeFormatter;
import java.util.ArrayList;
import java.util.Collections;
import java.util.LinkedList;
import java.util.List;

public class ActivityLogger implements HospitalEventListener {

    private static final DateTimeFormatter TIME = DateTimeFormatter.ofPattern("HH:mm");

    private final int maxEntries;
    private final LinkedList<String> entries = new LinkedList<>();

    public ActivityLogger() {
        this(50);
    }

    public ActivityLogger(int maxEntries) {
        this.maxEntries = Math.max(1, maxEntries);
    }

    @Override
    public synchronized void onEvent(HospitalEvent event) {
        entries.addFirst(event.getOccurredAt().format(TIME) + "  " + event.describe()); // newest first
        while (entries.size() > maxEntries) {
            entries.removeLast();
        }
    }

    /** Newest first, read-only copy. */
    public synchronized List<String> getRecent() {
        return Collections.unmodifiableList(new ArrayList<>(entries));
    }

    public synchronized List<String> getRecent(int limit) {
        List<String> all = new ArrayList<>(entries);
        return Collections.unmodifiableList(all.subList(0, Math.min(Math.max(limit, 0), all.size())));
    }
}

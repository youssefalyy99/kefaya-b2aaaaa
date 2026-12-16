package finalproject;

import java.util.List;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.CopyOnWriteArrayList;

public class EventBus {

    private final Map<Class<? extends HospitalEvent>, List<HospitalEventListener>> listeners =new ConcurrentHashMap<>();

    public void subscribe(Class<? extends HospitalEvent> type, HospitalEventListener listener) {
        if (type == null || listener == null) {
            return;
        }
        List<HospitalEventListener> list =listeners.computeIfAbsent(type, t -> new CopyOnWriteArrayList<>());
        if (!list.contains(listener)) {
            list.add(listener);
        }
    }

    public void unsubscribe(HospitalEventListener listener) {
        for (List<HospitalEventListener> list : listeners.values()) {
            list.remove(listener);
        }
    }

    public void publish(HospitalEvent event) {
        if (event == null) {
            return;
        }
        for (Map.Entry<Class<? extends HospitalEvent>, List<HospitalEventListener>> entry
                : listeners.entrySet()) {
            if (entry.getKey().isInstance(event)) {
                for (HospitalEventListener listener : entry.getValue()) {
                    deliver(listener, event);
                }
            }
        }
    }

    private void deliver(HospitalEventListener listener, HospitalEvent event) {
        try {
            listener.onEvent(event);
        } catch (RuntimeException e) {
            System.err.println("Listener " + listener.getClass().getSimpleName()
                    + " failed: " + e.getMessage());
        }
    }
}

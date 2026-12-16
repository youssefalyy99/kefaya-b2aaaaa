package finalproject;

import java.util.ArrayList;
import java.util.Collections;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.function.Consumer;

public class LowStockNotifier implements HospitalEventListener {

    private final Map<String, StockLow> lowItems = new LinkedHashMap<>();
    private volatile Consumer<String> alertSink = message -> { };

    public void setAlertSink(Consumer<String> alertSink) {
        this.alertSink = (alertSink == null) ? message -> { } : alertSink;
    }

    @Override
    public void onEvent(HospitalEvent event) {
        if (!(event instanceof StockLow)) {
            return;
        }
        StockLow low = (StockLow) event;
        synchronized (this) {
            lowItems.put(low.getMedicationId(), low);
        }
        alertSink.accept(low.describe());
    }

    public synchronized void clear(String medicationId) {
        lowItems.remove(medicationId);
    }

    public synchronized List<StockLow> getLowItems() {
        return Collections.unmodifiableList(new ArrayList<>(lowItems.values()));
    }
}

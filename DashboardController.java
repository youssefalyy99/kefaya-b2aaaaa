package finalproject;

import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.atomic.AtomicInteger;


public class DashboardController implements HospitalEventListener {

    private final Map<Class<? extends HospitalEvent>, AtomicInteger> counters = new ConcurrentHashMap<>();
    private volatile Runnable onChange = () -> { };

    public void setOnChange(Runnable onChange) {
        this.onChange = (onChange == null) ? () -> { } : onChange;
    }

    @Override
    public void onEvent(HospitalEvent event) {
        counters.computeIfAbsent(event.getClass(), c -> new AtomicInteger()).incrementAndGet();
        onChange.run();
    }

    public int countOf(Class<? extends HospitalEvent> type) {
        AtomicInteger n = counters.get(type);
        return (n == null) ? 0 : n.get();
    }

    public int getBookedCount() { return countOf(AppointmentBooked.class); }
    public int getCheckedInCount() { return countOf(PatientCheckedIn.class); }
    public int getCompletedConsultations() { return countOf(ConsultationCompleted.class); }
    public int getDispensedCount() { return countOf(MedicationDispensed.class); }
    public int getPaymentsCount() { return countOf(InvoicePaid.class); }
}

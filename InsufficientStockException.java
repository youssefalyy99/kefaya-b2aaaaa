package finalproject;

public class InsufficientStockException extends HospitalException {

    private final String medicationId;
    private final int requested;
    private final int available;

    public InsufficientStockException(String medicationId, int requested, int available) {
        super("INSUFFICIENT_STOCK", "Not enough stock for medication " + medicationId + ": requested " + requested + ", available " + available + ".");
        this.medicationId = medicationId;
        this.requested = requested;
        this.available = available;
    }

    public InsufficientStockException(Medication medication, int requested) {
        this(medication.getMedicationId(), requested, medication.getStockQty());
    }

    public String getMedicationId() { return medicationId; }
    public int getRequested() { return requested; }
    public int getAvailable() { return available; }
}

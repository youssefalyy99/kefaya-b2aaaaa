package finalproject;


public class StockLow extends HospitalEvent {

    private final String medicationId;
    private final String medicationName;
    private final int stockQty;
    private final int reorderLevel;

    public StockLow(Medication medication) {
        this.medicationId = medication.getMedicationId();
        this.medicationName = medication.getName();
        this.stockQty = medication.getStockQty();
        this.reorderLevel = medication.getReorderLevel();
    }

    public String getMedicationId() { return medicationId; }
    public String getMedicationName() { return medicationName; }
    public int getStockQty() { return stockQty; }
    public int getReorderLevel() { return reorderLevel; }

    @Override
    public String describe() {
        return "Low stock: " + medicationName + " (" + stockQty + " left, reorder at " + reorderLevel + ")";
    }
}

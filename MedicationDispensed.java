package finalproject;

public class MedicationDispensed extends HospitalEvent {

    private final String prescriptionId;
    private final String medicationId;
    private final String medicationName;
    private final int quantity;

    public MedicationDispensed(String prescriptionId, Medication medication, int quantity) {
        this.prescriptionId = prescriptionId;
        this.medicationId = medication.getMedicationId();
        this.medicationName = medication.getName();
        this.quantity = quantity;
    }

    public String getPrescriptionId() { return prescriptionId; }
    public String getMedicationId() { return medicationId; }
    public String getMedicationName() { return medicationName; }
    public int getQuantity() { return quantity; }

    @Override
    public String describe() {
        return "Prescription " + prescriptionId + " dispensed: " + quantity + " x " + medicationName;
    }
}

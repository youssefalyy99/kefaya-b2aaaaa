package finalproject;



public class InvoiceBuilder {
    private Invoice invoice;

    public InvoiceBuilder() {
        invoice = new Invoice();
    }

    public InvoiceBuilder forPatient(Patient patient) {
        if (patient == null) {
            throw new IllegalArgumentException("Patient cannot be null");
        }
        invoice.setPatient(patient);
        return this;
    }

    public InvoiceBuilder addConsultationFee(double fee) {
        if (fee < 0) {
            throw new IllegalArgumentException("Fee cannot be negative");
        }
        invoice.addItem(new InvoiceItem("Consultation fee", 1, fee));
        return this;
    }

    public InvoiceBuilder addMedication(Medication medication, int quantity) {
        if (medication == null || quantity <= 0) {
            throw new IllegalArgumentException("Invalid medication or quantity");
        }
        invoice.addItem(new InvoiceItem(medication.getName(), quantity, medication.getUnitPrice()));
        return this;
    }

  public InvoiceBuilder applyDiscount(double discount) {
    if (discount < 0) {
        throw new IllegalArgumentException("Discount cannot be negative");
    }

    if (discount > invoice.getSubtotal()) {
        throw new IllegalArgumentException("Discount cannot exceed subtotal");
    }

    invoice.setDiscount(discount);

    return this;
}

    public Invoice build() {
        if (invoice.getPatient() == null) {
            throw new IllegalStateException("Invoice must have a patient");
        }
        if (invoice.getItems().isEmpty()) {
            throw new IllegalStateException("Invoice must have at least one item");
        }
        invoice.calculateTotal();
        Invoice result = invoice;
        invoice = new Invoice();
        return result;
    }
}

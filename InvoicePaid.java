package finalproject;

public class InvoicePaid extends HospitalEvent {

    private final String invoiceId;
    private final double amount;

    public InvoicePaid(String invoiceId, double amount) {
        this.invoiceId = invoiceId;
        this.amount = amount;
    }

    public String getInvoiceId() { return invoiceId; }
    public double getAmount() { return amount; }

    @Override
    public String describe() {
        return String.format("Payment of EGP %.2f received for invoice %s", amount, invoiceId);
    }
}

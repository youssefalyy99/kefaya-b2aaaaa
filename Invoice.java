package finalproject;
import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.UUID;




public class Invoice {
  private String invoiceId=UUID.randomUUID().toString();;
  private LocalDateTime issuedAt=LocalDateTime.now();;
  private double subtotal;
  private double discount;
  private double totalAmount;
  private double paidAmount;
  private InvoiceStatus status= InvoiceStatus.UNPAID;;
  private ArrayList<Payment> payments = new ArrayList<>();
  private Patient patient;
  private ArrayList<InvoiceItem> items = new ArrayList<>();
 

  
  public void setDiscount(double discount) {
    this.discount = discount;
}
  
  void setIssuedAt(LocalDateTime issuedAt) {
    this.issuedAt = issuedAt;
}

  
  public double getSubtotal() {
          subtotal = 0;

    for (InvoiceItem item : items) {
        subtotal += item.getLineTotal();
    }

    return subtotal;
}
  
void calculateTotal() {
    if (discount > getSubtotal()) {
        throw new IllegalStateException("Discount cannot exceed subtotal");
    }
    totalAmount = getSubtotal() - discount;
}
  
  
  public void addItem(InvoiceItem item) {
    if (item == null) {
        throw new IllegalArgumentException("Item cannot be null");
    }

    items.add(item);
}
  
public void setPatient(Patient patient) {
        this.patient = patient;
    }

public Patient getPatient() {
    return patient;
}

public ArrayList<InvoiceItem> getItems() {
    return items;
}

public double getBalance(){
  return totalAmount - paidAmount;
}

public void setstatus(){
      
}


public boolean isSettled() {
    return getBalance() == 0;
}

public void applyPayment(Payment payment){
    if(payment == null){
        throw new IllegalArgumentException("Payment cannot be null");
    }

    if(payment.getAmount()<= 0) {
        throw new IllegalArgumentException("Invalid payment amount");
    }

    if (payment.getAmount() > getBalance()) {
        throw new IllegalArgumentException("Payment exceeds remaining balance");
    }

    payments.add(payment); 
    paidAmount += payment.getAmount();

    
    if (paidAmount == totalAmount) {
        status = InvoiceStatus.PAID;
    } else {
        status = InvoiceStatus.PARTIALLY_PAID;
    }
    
}



}


package finalproject;
import java.time.LocalDateTime;
import java.util.ArrayList;





public class Invoice {
  private String invoiceId;
  private LocalDateTime issuedAt;
  private double subtotal;
  private double discount;
  private double totalAmount;
  private double paidAmount;
  private InvoiceStatus status;
  private ArrayList<Payment> payments = new ArrayList<>();
  
  
  
  
  public Invoice(String invoiceId,double subtotal,double discount,double paidAmount){
     
      if (subtotal < 0 || discount < 0 || discount > subtotal || paidAmount<0 || paidAmount > subtotal-discount){
    throw new IllegalArgumentException("Invalid invoice values");
}
      
      
      this.invoiceId = invoiceId;
      this.subtotal = subtotal;
      this.discount = discount;
      this.totalAmount = subtotal-discount;
      this.paidAmount = paidAmount;
      this.issuedAt=LocalDateTime.now();
      
      
      if (totalAmount == paidAmount){status = InvoiceStatus.PAID;}
      else if (paidAmount > 0) {status = InvoiceStatus.PARTIALLY_PAID;} 
      else {status = InvoiceStatus.UNPAID;}
      
  }

public double getBalance(){
  return totalAmount - paidAmount;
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


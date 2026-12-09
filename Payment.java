package finalproject;
import java.time.LocalDateTime;


public class Payment {
    private String paymentId;
    private double amount;
    private LocalDateTime paidAt;
    private PaymentMethod method;
    
     public Payment(String paymentId, double amount, PaymentMethod method){
          if (amount < 0){
        throw new IllegalArgumentException("Amount cannot be negative");
    }
        this.paymentId = paymentId;
        this.amount = amount;
        this.method = method;
        this.paidAt = LocalDateTime.now();
    }
     
     
     public double getAmount(){
      return amount;
     }
}

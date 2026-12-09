package finalproject;


public class InvoiceItem {
   private String description;
   private int quantity;
   private double unitPrice;
   
   public InvoiceItem(String description,int quantity,double unitPrice){
   if(quantity <0 || unitPrice <0){
       throw new IllegalArgumentException("Error. Negative value detected");
   }
       
   this.description = description;
   this.quantity = quantity;
   this.unitPrice = unitPrice;
   
   }
   
   public double getLineTotal(){
   return quantity*unitPrice;
   }
}

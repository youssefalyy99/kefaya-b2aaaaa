/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package finalproject;

/**
 *
 * @author Mega Store
 */
public class Medication {

    private String medicationId;
    private String name;
    private double unitPrice;
    private int stockQty;
    private int reorderLevel;

    public Medication(String medicationId, String name, double unitPrice, int stockQty, int reorderLevel) {
        this.medicationId = medicationId;
        this.name = name;
        this.unitPrice = unitPrice;
        this.stockQty = stockQty;
        this.reorderLevel = reorderLevel;
    }

    public String getMedicationId() {
        return medicationId;
    }

    public String getName() {
        return name;
    }

    public double getUnitPrice() {
        return unitPrice;
    }

    public int getStockQty() {
        return stockQty;
    }

    public int getReorderLevel() {
        return reorderLevel;
    }

    public boolean hasStock(int qty) {
        return (qty > 0) && (stockQty >= qty);
    }

    public void deduct(int qty) {
        if (hasStock(qty)) {
            stockQty -= qty;
        }
    }

    public boolean isLowStock() {
        return stockQty <= reorderLevel;
    }

}

/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package finalproject;

import java.time.LocalDateTime;
import java.util.List;

/**
 *
 * @author Mega Store
 */
public class Prescription {
    private String prescriptionId;
    private LocalDateTime issuedAt;
    private PrescriptionStatus status;
    
    private List<PrescriptionItem> items;

    public Prescription(String prescriptionId, LocalDateTime issuedAt, PrescriptionStatus status, List<PrescriptionItem> items) {
        this.prescriptionId = prescriptionId;
        this.issuedAt = issuedAt;
        this.status = status;
        this.items = items;
    }
    
    
    public void addItem(PrescriptionItem item){
        items.add(item);
    }
    
    public boolean isFullDispensed(){
        for (PrescriptionItem item : items) {
            if(item.remainingQty() > 0){
                return false;
            }
        }
        return !items.isEmpty();
    }
}

/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package finalproject;

import java.time.LocalDateTime;

/**
 *
 * @author Mega Store
 */
public class QueueEntry {
    private String token;
    private String appointmentId;
    private PriorityLevel priority;
    private QueueStatus status;
    private LocalDateTime arrivedAt;

    public QueueEntry(String token, String appointmentId, PriorityLevel priority, QueueStatus status, LocalDateTime arrivedAt) {
        this.token = token;
        this.appointmentId = appointmentId;
        this.priority = priority;
        this.status = status;
        this.arrivedAt = arrivedAt;
    }

    public String getToken() {
        return token;
    }

    public String getAppointmentId() {
        return appointmentId;
    }

    public PriorityLevel getPriority() {
        return priority;
    }

    public QueueStatus getStatus() {
        return status;
    }

    public LocalDateTime getArrivedAt() {
        return arrivedAt;
    }

    public void setStatus(QueueStatus status) {
        this.status = status;
    }
    
    
    
    public boolean isWaiting(){
        return status == QueueStatus.WAITING;
    }
}

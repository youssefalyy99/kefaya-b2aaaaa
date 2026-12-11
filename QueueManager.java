/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package finalproject;

import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;

/**
 *
 * @author Mega Store
 */
public class QueueManager {

    private QueuePriorityStrategy strategy;
    private List<QueueEntry> entries;
    private int tokenCounter;

    public QueueManager(QueuePriorityStrategy strategy, List<QueueEntry> entries) {
        this.strategy = strategy;
        if (entries == null) {
            this.entries = new ArrayList<>();
        } else {
            this.entries = new ArrayList<>(entries);
        }
       this.tokenCounter = this.entries.size();
    }

    public List<QueueEntry> getWaiting() {
        List<QueueEntry> waiting = new ArrayList<>();
        for (QueueEntry entry : entries) {
            if (entry.isWaiting()) {
                waiting.add(entry);
            }
        }
        waiting.sort(strategy::compare);
        return waiting;
    }

    public QueueEntry checkIn(Appointment appointment, PriorityLevel priority) {
        tokenCounter++;
        String token = String.format("Q-%03d", tokenCounter);
        QueueEntry entry = new QueueEntry(token, appointment.getAppointmentId(), priority, QueueStatus.WAITING, LocalDateTime.now());
        entries.add(entry);
        return entry;
    }

    public QueueEntry callNext(Doctor doctor) {
        List<QueueEntry> waiting = getWaiting();
        if (waiting.isEmpty()) {
            return null;
        }

        QueueEntry next = waiting.get(0);
        next.setStatus(QueueStatus.CALLED);

        return next;
    }

    public void markNoResponse(QueueEntry enter) {
        if (enter != null) {
            enter.setStatus(QueueStatus.NO_RESPONSE);
        }
    }

    public void setStrategy(QueuePriorityStrategy strategy) {
        this.strategy = strategy;
    }

}

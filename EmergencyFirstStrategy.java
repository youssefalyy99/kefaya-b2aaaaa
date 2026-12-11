/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package finalproject;

/**
 *
 * @author Mega Store
 */
public class EmergencyFirstStrategy implements QueuePriorityStrategy{

    @Override
    public int compare(QueueEntry a, QueueEntry b) {
        int byPriority = b.getPriority().compareTo(a.getPriority());
        if(byPriority != 0){
            return byPriority;
        }
        return a.getArrivedAt().compareTo(b.getArrivedAt());
    }

    @Override
    public String name() {
        return "Emergency First";
    }
    
}

/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package finalproject;

/**
 *
 * @author Mega Store
 */
public class FifoStrategy implements QueuePriorityStrategy{

    @Override
    public int compare(QueueEntry a, QueueEntry b) {
        return a.getArrivedAt().compareTo(b.getArrivedAt()); // zy strcomp btaaet el C
    }

    @Override
    public String name() {
        return "Fifo";
    }
    
}

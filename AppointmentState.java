/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package finalproject;

/**
 *
 * @author Mega Store
 */
public interface AppointmentState {

    Result checkIn(Appointment a);

    Result start(Appointment a);

    Result complete(Appointment a);

    Result cancel(Appointment a);

    Result markNoShow(Appointment a);

    AppointmentStatus status();

}

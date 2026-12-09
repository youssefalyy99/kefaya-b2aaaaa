/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package finalproject;

/**
 *
 * @author Mega Store
 */
public class CancelledState implements AppointmentState{

    @Override
    public Result checkIn(Appointment a) {
    return Result.fail("Cannot check in an appointment that is CANCELLED");

    }

    @Override
    public Result start(Appointment a) {
        return Result.fail("Cannot start  an appointment that is CANCELLED");
    }

    @Override
    public Result complete(Appointment a) {
        return Result.fail("Cannot complete  an appointment that is CANCELLED");
    }

    @Override
    public Result cancel(Appointment a) {
        return Result.fail("Cannot cancel  an appointment that is CANCELLED");
    }

    @Override
    public Result markNoShow(Appointment a) {
        return Result.fail("Cannot mark as noshow an appointment that is CANCELLED");
    }

    @Override
    public AppointmentStatus status() {
        return AppointmentStatus.CANCELLED;
    }
    
    
}

/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package finalproject;

/**
 *
 * @author Mega Store
 */
public class CheckedInState implements AppointmentState{

    @Override
    public Result checkIn(Appointment a) {
        return Result.fail("Cannot check in an appointment that is CHECKED_IN");
    }

    @Override
    public Result start(Appointment a) {
        a.setState(new InProgressState() );
        return Result.ok(a);
    }

    @Override
    public Result complete(Appointment a) {
        return Result.fail("Cannot Complete an appointment that is CHECKED_IN");
 
    }

    @Override
    public Result cancel(Appointment a) {
        a.setState(new CancelledState() );
        return Result.ok(a);
    }
    

    @Override
    public Result markNoShow(Appointment a) {
        a.setState(new NoShowState() );
        return Result.ok(a);
    }

    @Override
    public AppointmentStatus status() {
        return AppointmentStatus.CHECKED_IN;
    }
    
}

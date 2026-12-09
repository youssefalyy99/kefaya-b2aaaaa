/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package finalproject;

/**
 *
 * @author Mega Store
 */
public class BookedState implements AppointmentState {

    @Override
    public Result checkIn(Appointment a) {
        a.setState(new CheckedInState());
        return Result.ok(a);
    }

    @Override
    public Result start(Appointment a) {
        return Result.fail("Can not start an appointment that is BOOKED ");
    }

    @Override
    public Result complete(Appointment a) {
        return Result.fail("Cannot complete an appointment that is BOOKED");

    }

    @Override
    public Result cancel(Appointment a) {
        a.setState(new CancelledState());
        return Result.ok(a);
    }

    @Override
    public Result markNoShow(Appointment a) {
        a.setState(new NoShowState());
        return Result.ok(a);
    }

    @Override
    public AppointmentStatus status() {
        return AppointmentStatus.BOOKED;
    }

}

/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package finalproject;

/**
 *
 * @author Mega Store
 */
public class InProgressState implements AppointmentState {

    @Override
    public Result checkIn(Appointment a) {
        return Result.fail("Cannot check in an appointment that is IN_PROGRESS");
    }

    @Override
    public Result start(Appointment a) {
          return Result.fail("Cannot start an appointment that is IN_PROGRESS");
    }

    @Override
    public Result complete(Appointment a) {
        a.setState(new CompletedState() );
        return Result.ok(a);
    }

    @Override
    public Result cancel(Appointment a) {
          return Result.fail("Cannot cancel in an appointment that is IN_PROGRESS");
    }

    @Override
    public Result markNoShow(Appointment a) {
          return Result.fail("Cannot mark as noShow in an appointment that is IN_PROGRESS");
    }

    @Override
    public AppointmentStatus status() {
        return AppointmentStatus.IN_PROGRESS;
    }

}

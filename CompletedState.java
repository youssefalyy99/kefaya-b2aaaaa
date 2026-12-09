package finalproject;

/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
/**
 *
 * @author Mega Store
 */
public class CompletedState implements AppointmentState {

    @Override
    public Result checkIn(Appointment a) {
        return Result.fail("Cannot check in an appointment that is COMPLETED");

    }

    @Override
    public Result start(Appointment a) {
        return Result.fail("Cannot start an appointment that is COMPLETED");
    }

    @Override
    public Result complete(Appointment a) {
        return Result.fail("Cannot complete in an appointment that is COMPLETED");
    }

    @Override
    public Result cancel(Appointment a) {
        return Result.fail("Cannot cancel an appointment that is COMPLETED");
    }

    @Override
    public Result markNoShow(Appointment a) {
        return Result.fail("Cannot mark as noshow an appointment that is COMPLETED");
    }

    @Override
    public AppointmentStatus status() {
        return AppointmentStatus.COMPLETED;
    }

}

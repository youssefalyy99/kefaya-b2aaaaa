package finalproject;

import java.time.LocalDate;
import java.time.LocalTime;

public class AppointmentBooked extends HospitalEvent {

    private final String appointmentId;
    private final String doctorId;
    private final LocalDate date;
    private final LocalTime startTime;

    public AppointmentBooked(Appointment appointment) {
        this.appointmentId = appointment.getAppointmentId();
        this.doctorId = appointment.getDoctor().getUserId();
        this.date = appointment.getDate();
        this.startTime = appointment.getStartTime();
    }

    public String getAppointmentId() { return appointmentId; }
    public String getDoctorId() { return doctorId; }
    public LocalDate getDate() { return date; }
    public LocalTime getStartTime() { return startTime; }

    @Override
    public String describe() {
        return "Appointment " + appointmentId + " booked for " + date + " " + startTime;
    }
}

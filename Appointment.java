package finalproject;
import java.time.LocalDate;
import java.time.LocalTime;

public class Appointment {

    private String appointmentId;
    private LocalDate date;
    private LocalTime startTime;
    private AppointmentStatus status;
    private AppointmentState state;

    
    private Patient patient;
    private Doctor doctor;

    public Appointment(String appointmentId, Patient patient, Doctor doctor,
                       LocalDate date, LocalTime startTime) {
        this.appointmentId = appointmentId;
        this.patient = patient;
        this.doctor = doctor;
        this.date = date;
        this.startTime = startTime;
        setState(new BookedState());
    }

    

    public Result checkIn() {
        return state.checkIn(this);
    }

    public Result start() {
        return state.start(this);
    }

    public Result complete() {
        return state.complete(this);
    }

    public Result cancel() {
        return state.cancel(this);
    }

    public Result markNoShow() {
        return state.markNoShow(this);
    }

   
    public Result reschedule(LocalDate newDate, LocalTime newTime) {
        if (status != AppointmentStatus.BOOKED) {
            return Result.fail("Only a BOOKED appointment can be rescheduled");
        }
        this.date = newDate;
        this.startTime = newTime;
        return Result.ok(this);
    }

    public void setState(AppointmentState state) {
        this.state = state;
        this.status = state.status();
    }

    public String getAppointmentId() {
        return appointmentId;
    }

    public LocalDate getDate() {
        return date;
    }

    public LocalTime getStartTime() {
        return startTime;
    }

    public AppointmentStatus getStatus() {
        return status;
    }

    public Patient getPatient() {
        return patient;
    }

    public Doctor getDoctor() {
        return doctor;
    }
}
package finalproject;

public class PatientCheckedIn extends HospitalEvent {

    private final String appointmentId;
    private final String token;
    private final PriorityLevel priority;

    public PatientCheckedIn(QueueEntry entry) {
        this.appointmentId = entry.getAppointmentId();
        this.token = entry.getToken();
        this.priority = entry.getPriority();
    }

    public String getAppointmentId() { return appointmentId; }
    public String getToken() { return token; }
    public PriorityLevel getPriority() { return priority; }

    @Override
    public String describe() {
        return "Patient checked in (token " + token + ", " + priority + ")";
    }
}

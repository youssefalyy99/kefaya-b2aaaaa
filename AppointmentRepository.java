package finalproject;

import java.time.LocalDate;
import java.time.LocalTime;

public class AppointmentRepository extends FileRepository<Appointment> {

    private PatientRepository patients;
    private DoctorRepository doctors;

    public AppointmentRepository(DataStore store, PatientRepository patients, DoctorRepository doctors) {
        super(store, "appointments.txt");
        this.patients = patients;
        this.doctors = doctors;
    }

    @Override
    protected String idOf(Appointment a) {
        return a.getAppointmentId();
    }

    // an appointment stores only the ids of its patient and doctor
    @Override
    protected String toLine(Appointment a) {
        return join(a.getAppointmentId(),
                a.getPatient().getPatientId(),
                a.getDoctor().getUserId(),
                a.getDate().toString(),
                a.getStartTime().toString(),
                a.getStatus().name());
    }

    @Override
    protected Appointment fromLine(String line) {
        String[] f = split(line);
        Patient patient = patients.findById(f[1]).orElseThrow(
                () -> new DataAccessException("Patient " + f[1] + " not found for appointment " + f[0]));
        Doctor doctor = doctors.findById(f[2]).orElseThrow(
                () -> new DataAccessException("Doctor " + f[2] + " not found for appointment " + f[0]));

        Appointment appointment = new Appointment(f[0], patient, doctor,
                LocalDate.parse(f[3]), LocalTime.parse(f[4]));

        // a new appointment starts BOOKED; move it to the saved state
        switch (AppointmentStatus.valueOf(f[5])) {
            case CHECKED_IN:
                appointment.setState(new CheckedInState());
                break;
            case IN_PROGRESS:
                appointment.setState(new InProgressState());
                break;
            case COMPLETED:
                appointment.setState(new CompletedState());
                break;
            case CANCELLED:
                appointment.setState(new CancelledState());
                break;
            case NO_SHOW:
                appointment.setState(new NoShowState());
                break;
            default:
                break;
        }
        return appointment;
    }
}
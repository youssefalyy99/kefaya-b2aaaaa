package finalproject;

public class ConsultationCompleted extends HospitalEvent {

    private final String consultationId;
    private final String patientId;
    private final String doctorId;

    public ConsultationCompleted(Consultation consultation) {
        this.consultationId = consultation.getConsultationId();
        this.patientId = consultation.getPatientId();
        this.doctorId = consultation.getDoctorId();
    }

    public String getConsultationId() { return consultationId; }
    public String getPatientId() { return patientId; }
    public String getDoctorId() { return doctorId; }

    @Override
    public String describe() {
        return "Consultation " + consultationId + " completed for patient " + patientId;
    }
}

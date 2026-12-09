package finalproject;

import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

/**One doctor-patient visit. Owns its vital signs and test requests and optionally references the prescription issued during the visit.*/
public class Consultation {
    private final String consultationId;
    private final String patientId;
    private final String doctorId;
    private final LocalDateTime startedAt;
    private String symptoms;
    private String diagnosis;
    private String notes;
    private LocalDateTime completedAt;
    private VitalSigns vitals;            // 0..1 5lybalk a belal , ba7ebk a joe :)
    private final List<TestRequest> tests = new ArrayList<>();
    private Prescription prescription;           // 0..1  a5oya el mehalawy UwU

    public Consultation(String consultationId, String patientId, String doctorId, LocalDateTime startedAt) {
        this.consultationId = consultationId;
        this.patientId = patientId;
        this.doctorId = doctorId;
        this.startedAt = startedAt;
    }

    public boolean isCompleted() {
        return completedAt != null;
    }

    // ---- clinical data (all rejected once the consultation is completed) ----

    public boolean recordSymptoms(String symptoms) {
        if (isCompleted() || isBlank(symptoms)) return false;
        this.symptoms = symptoms.trim();
        return true;
    }

    public boolean recordDiagnosis(String diagnosis) {
        if (isCompleted() || isBlank(diagnosis)) return false;
        this.diagnosis = diagnosis.trim();
        return true;
    }

    public boolean addNotes(String notes) {
        if (isCompleted() || isBlank(notes)) return false;
        this.notes = notes.trim();
        return true;
    }

    public boolean recordVitals(VitalSigns vitals) {
        if (isCompleted() || vitals == null) return false;
        this.vitals = vitals;
        return true;
    }

    public TestRequest requestTest(String testName) {
        if (isCompleted() || isBlank(testName)) return null;
        String name = testName.trim();
        for (TestRequest t : tests) {    // prevent duplicate active requests
            if (t.getTestName().equalsIgnoreCase(name)&& t.getStatus() != TestStatus.CANCELLED) {
                return null;
            }
        }
        TestRequest request = new TestRequest( consultationId + "-T" + (tests.size() + 1), name, LocalDateTime.now());
        tests.add(request);
        return request;
    }

    public boolean attachPrescription(Prescription prescription) {
        if (isCompleted() || prescription == null || this.prescription != null) return false;
        this.prescription = prescription;
        return true;
    }

    /** A consultation can finish only when a diagnosis has been recorded.    fe el mona2sha rasmy */ 
    public boolean canComplete() {
        return !isCompleted() && !isBlank(diagnosis);
    }

    public boolean complete() {
        if (!canComplete()) return false;
        this.completedAt = LocalDateTime.now();
        return true;
    }

    private static boolean isBlank(String s) {
        return s == null || s.trim().isEmpty();
    }

    public String getConsultationId() { return consultationId; }
    public String getPatientId() { return patientId; }
    public String getDoctorId() { return doctorId; }
    public LocalDateTime getStartedAt() { return startedAt; }
    public LocalDateTime getCompletedAt() { return completedAt; }
    public String getSymptoms() { return symptoms; }
    public String getDiagnosis() { return diagnosis; }
    public String getNotes() { return notes; }
    public VitalSigns getVitals() { return vitals; }
    public Prescription getPrescription() { return prescription; }
    public List<TestRequest> getTests() { return Collections.unmodifiableList(tests); } //*cannot add or remove items directly.
}

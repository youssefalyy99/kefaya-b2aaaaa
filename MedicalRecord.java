package finalproject;

import java.util.ArrayList;
import java.util.Collections;
import java.util.Comparator;
import java.util.List;

public class MedicalRecord {
    private final String recordId;
    private final String patientId;
    private final List<Consultation> consultations = new ArrayList<>();

    public MedicalRecord(String recordId, String patientId) {
        this.recordId = recordId;
        this.patientId = patientId;
    }

    public boolean addConsultation(Consultation consultation) {
        if (consultation == null || !patientId.equals(consultation.getPatientId())) {
            return false;
        }
        for (Consultation c : consultations) {
            if (c.getConsultationId().equals(consultation.getConsultationId())) {
                return false;
            }
        }
        consultations.add(consultation);
        return true;
    }

    /** Full history, newest first (read-only view).   VIP*/
    public List<Consultation> getHistory() {
        List<Consultation> sorted = new ArrayList<>(consultations);
        sorted.sort(Comparator.comparing(Consultation::getStartedAt).reversed());
        return Collections.unmodifiableList(sorted);
    }

    
    public List<Consultation> getCompletedHistory() {
        List<Consultation> done = new ArrayList<>();
        for (Consultation c : getHistory()) {
            if (c.isCompleted()) done.add(c);
        }
        return done;
    }

    public String getRecordId() { return recordId; }
    public String getPatientId() { return patientId; }
}

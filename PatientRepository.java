package finalproject;

import java.time.LocalDate;

public class PatientRepository extends FileRepository<Patient> {

    public PatientRepository(DataStore store) {
        super(store, "patients.txt");
    }

    @Override
    protected String idOf(Patient p) {
        return p.getPatientId();
    }

    @Override
    protected String toLine(Patient p) {
        return join(p.getPatientId(), p.getName(), p.getPhone(), p.getAddress(),
                p.getEmergencyContact(), p.getDateofbirth().toString());
    }

    @Override
    protected Patient fromLine(String line) {
        String[] f = split(line);
        // same order as the Patient constructor:
        // patientId, name, phone, address, emergencyContact, dateOfBirth
        return new Patient(f[0], f[1], f[2], f[3], f[4], LocalDate.parse(f[5]));
    }
}
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

public class Department {
    private final String departmentId;
    private String name;
    private boolean active;
    private final List<Doctor> doctors = new ArrayList<>();

    public Department(String departmentId, String name) {
        if (departmentId == null || departmentId.isBlank()) {
            throw new IllegalArgumentException("Department id is required.");
        }
        if (name == null || name.isBlank()) {
            throw new IllegalArgumentException("Department name is required.");
        }
        this.departmentId = departmentId.trim();
        this.name = name.trim();
        this.active = true;
    }


    // rakezz ma3aya hena 4wya
    public boolean addDoctor(Doctor doctor) {
        // lw el doctor m4 active rg3 false dy sahla
        if (doctor == null || !doctor.isActive() || !active) {
            return false;
        }
        // lw el department fyha el doctor already tmam dy sahla brdo
        if (doctors.contains(doctor)) {
            return false;
        }
        // hna b2a, hatly el department el 2adym bta3 el doctor w 4ylo mn henakkkkk
        Department previous = doctor.getDepartment();
        if (previous != null && previous != this) {
            previous.doctors.remove(doctor);
        }
        doctor.setDepartment(this);
        doctors.add(doctor);
        return true;
    }

    public void deactivate(){this.active = false;}
    public boolean isActive(){return active;}
    public String getDepartmentId(){return departmentId;}
    public String getName(){return name;}
    
    public void setName(String name) {
        if (name == null || name.isBlank()) {
            throw new IllegalArgumentException("Department name is required.");
        }
        this.name = name.trim();
    }
    public List<Doctor> getDoctors() {return Collections.unmodifiableList(doctors);}
    @Override
    public String toString() {return "Department{id=" + departmentId + ", name=" + name + "}";}
}
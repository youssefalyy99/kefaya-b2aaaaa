import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.Objects;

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

    public boolean addDoctor(Doctor doctor) {
        if (doctor == null || !doctor.isActive() || !active) {
            return false;
        }
        if (doctors.contains(doctor)) {
            return false;
        }
        Department previous = doctor.getDepartment();
        if (previous != null && previous != this) {
            previous.doctors.remove(doctor);
        }
        doctor.setDepartment(this);
        doctors.add(doctor);
        return true;
    }

    public void deactivate() {
        this.active = false;
    }

    public boolean isActive() {
        return active;
    }

    public String getDepartmentId() {
        return departmentId;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        if (name == null || name.isBlank()) {
            throw new IllegalArgumentException("Department name is required.");
        }
        this.name = name.trim();
    }

    public List<Doctor> getDoctors() {
        return Collections.unmodifiableList(doctors);
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) {
            return true;
        }
        if (!(o instanceof Department)) {
            return false;
        }
        return departmentId.equals(((Department) o).departmentId);
    }

    @Override
    public int hashCode() {
        return Objects.hash(departmentId);
    }

    @Override
    public String toString() {
        return "Department{id=" + departmentId + ", name=" + name + "}";
    }
}
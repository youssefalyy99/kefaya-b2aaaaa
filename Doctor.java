import java.time.LocalDate;
import java.time.LocalTime;
import java.time.temporal.ChronoUnit;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

public class Doctor extends User {

    private String specialty;
    private double consultationFee;
    private int appointmentDurationMin;
    private Department department;
    private final List<WorkingSchedule> schedules = new ArrayList<>();

    public Doctor(
        String userId,
        String username,
        String passwordHash,
        String fullName,
        String specialty,
        double consultationFee,
        int appointmentDurationMin,
        Department department,
        List<WorkingSchedule> initialSchedules)
        {
        super(userId, username, passwordHash, fullName, Role.DOCTOR);
        if (specialty == null || specialty.isBlank()) {throw new IllegalArgumentException("Specialty is required.");}
        if (Double.isNaN(consultationFee) || Double.isInfinite(consultationFee) || consultationFee < 0) {
            throw new IllegalArgumentException("Consultation fee must be zero or more.");
        }
        if (appointmentDurationMin <= 0) {
            throw new IllegalArgumentException("Appointment duration must be greater than zero.");
        }
        if (department == null || !department.isActive()) {
            throw new IllegalArgumentException("An active department is required.");
        }
        if (initialSchedules == null || initialSchedules.isEmpty()) {
            throw new IllegalArgumentException("A doctor needs at least one working schedule.");
        }
        this.specialty = specialty.trim();
        this.consultationFee = consultationFee;
        this.appointmentDurationMin = appointmentDurationMin;
        this.department = department;
        for (WorkingSchedule schedule : initialSchedules) {
            addSchedule(schedule);
        }
        department.addDoctor(this);
    }

    public boolean worksAt(LocalDate date, LocalTime time) {
        if (date == null || time == null) {
            return false;
        }
        for (WorkingSchedule schedule : schedules) {
            if (schedule.getDayOfWeek() == date.getDayOfWeek() && schedule.covers(time)) {
                return true;
            }
        }
        return false;
    }

    public boolean isAvailable(LocalDate date, LocalTime slot) {
        if (!isActive() || date == null || slot == null) {
            return false;
        }
        LocalTime slotEnd = slot.plusMinutes(appointmentDurationMin);
        if (slotEnd.isBefore(slot)) {
            return false;
        }
        for (WorkingSchedule schedule : schedules) {
            if (schedule.getDayOfWeek() != date.getDayOfWeek() || !schedule.covers(slot)) {
                continue;
            }
            boolean endsInside = !slotEnd.isAfter(schedule.getEndTime());
            long minutesFromStart = ChronoUnit.MINUTES.between(schedule.getStartTime(), slot);
            boolean onGrid = minutesFromStart % appointmentDurationMin == 0;
            if (endsInside && onGrid) {
                return true;
            }
        }
        return false;
    }

    public final void addSchedule(WorkingSchedule schedule) {
        if (schedule == null) {
            throw new IllegalArgumentException("Schedule is required.");
        }
        for (WorkingSchedule existing : schedules) {
            if (existing.overlaps(schedule)) {
                throw new IllegalArgumentException(
                        "Schedule overlaps an existing schedule on " + schedule.getDayOfWeek() + ".");
            }
        }
        schedules.add(schedule);
    }
        // 7agat 3abeettaaa
    public List<WorkingSchedule> getSchedules() { return Collections.unmodifiableList(schedules); }
    public String getSpecialty() { return specialty; }
    public double getConsultationFee() { return consultationFee; }
    public int getAppointmentDurationMin() { return appointmentDurationMin; }
    public Department getDepartment() { return department; }
    public void setSpecialty(String specialty) {
        if (specialty == null || specialty.isBlank()) {
            throw new IllegalArgumentException("Specialty is required.");
        }
        this.specialty = specialty.trim();
    }
    public void setConsultationFee(double consultationFee) {
        if (Double.isNaN(consultationFee) || Double.isInfinite(consultationFee) || consultationFee < 0) {
            throw new IllegalArgumentException("Consultation fee must be zero or more.");
        }
        this.consultationFee = consultationFee;
    }
    public void setAppointmentDurationMin(int appointmentDurationMin) {
        if (appointmentDurationMin <= 0) {
            throw new IllegalArgumentException("Appointment duration must be greater than zero.");
        }
        this.appointmentDurationMin = appointmentDurationMin;
    }
    void setDepartment(Department department) {
        if (department == null) {
            throw new IllegalArgumentException("Department is required.");
        }
        this.department = department;
    }
}

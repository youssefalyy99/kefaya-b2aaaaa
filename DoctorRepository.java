package finalproject;

import java.time.DayOfWeek;
import java.time.LocalTime;
import java.util.ArrayList;
import java.util.List;

public class DoctorRepository extends FileRepository<Doctor> {

    private DepartmentRepository departments;

    public DoctorRepository(DataStore store, DepartmentRepository departments) {
        super(store, "doctors.txt");
        this.departments = departments;
    }

    @Override
    protected String idOf(Doctor d) {
        return d.getUserId();
    }

    // a doctor stores only the id of its department
    @Override
    protected String toLine(Doctor d) {
        return join(d.getUserId(), d.getUsername(), d.getPasswordHash(), d.getFullName(),
                d.getSpecialty(),
                String.valueOf(d.getConsultationFee()),
                String.valueOf(d.getAppointmentDurationMin()),
                d.getDepartment().getDepartmentId(),
                String.valueOf(d.isActive()),
                schedulesToText(d.getSchedules()));
    }

    @Override
    protected Doctor fromLine(String line) {
        String[] f = split(line);
        Department department = departments.findById(f[7]).orElseThrow(
                () -> new DataAccessException("Department " + f[7] + " not found for doctor " + f[0]));

        // the Doctor constructor needs an active department, so switch it on for a moment
        boolean departmentWasActive = department.isActive();
        if (!departmentWasActive) {
            department.activate();
        }
        Doctor doctor = new Doctor(f[0], f[1], f[2], f[3], f[4],
                Double.parseDouble(f[5]),
                Integer.parseInt(f[6]),
                department,
                textToSchedules(f[9]));
        if (!departmentWasActive) {
            department.deactivate();
        }

        if (!Boolean.parseBoolean(f[8])) {
            doctor.deactivate();
        }
        return doctor;
    }

    // MONDAY,09:00,17:00;TUESDAY,10:00,14:00
    private String schedulesToText(List<WorkingSchedule> schedules) {
        StringBuilder sb = new StringBuilder();
        for (WorkingSchedule s : schedules) {
            if (sb.length() > 0) {
                sb.append(';');
            }
            sb.append(s.getDayOfWeek()).append(',')
              .append(s.getStartTime()).append(',')
              .append(s.getEndTime());
        }
        return sb.toString();
    }

    private List<WorkingSchedule> textToSchedules(String text) {
        List<WorkingSchedule> schedules = new ArrayList<>();
        if (text.isEmpty()) {
            return schedules;
        }
        for (String part : text.split(";")) {
            String[] p = part.split(",");
            schedules.add(new WorkingSchedule(
                    DayOfWeek.valueOf(p[0]),
                    LocalTime.parse(p[1]),
                    LocalTime.parse(p[2])));
        }
        return schedules;
    }
}
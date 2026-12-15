import java.util.List;

public record UserData(
        String userId,
        String username,
        String passwordHash,
        String fullName,
        String specialty,
        double consultationFee,
        int appointmentDurationMin,
        Department department,
        List<WorkingSchedule> schedules) {

    public UserData(String userId, String username, String passwordHash, String fullName) {
        this(userId, username, passwordHash, fullName, null, 0, 0, null, null);
    }
}

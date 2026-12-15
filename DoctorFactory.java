public class DoctorFactory implements UserFactory {
    @Override
    public User create(UserData data) {
        return new Doctor(
                data.userId(),
                data.username(),
                data.passwordHash(),
                data.fullName(),
                data.specialty(),
                data.consultationFee(),
                data.appointmentDurationMin(),
                data.department(),
                data.schedules());
    }
}

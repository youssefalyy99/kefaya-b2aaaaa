public class ReceptionistFactory implements UserFactory {
    @Override
    public User create(UserData data) {
        return new Receptionist(
                data.userId(),
                data.username(),
                data.passwordHash(),
                data.fullName());
    }
}

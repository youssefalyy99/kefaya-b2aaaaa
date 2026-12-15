public class AdministratorFactory implements UserFactory {
    @Override
    public User create(UserData data) {
        return new Administrator(
                data.userId(),
                data.username(),
                data.passwordHash(),
                data.fullName());
    }
}

public class AccountantFactory implements UserFactory {
    @Override
    public User create(UserData data) {
        return new Accountant(
                data.userId(),
                data.username(),
                data.passwordHash(),
                data.fullName());
    }
}

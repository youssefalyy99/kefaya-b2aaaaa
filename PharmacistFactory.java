public class PharmacistFactory implements UserFactory {
    @Override
    public User create(UserData data) {
        return new Pharmacist(
                data.userId(),
                data.username(),
                data.passwordHash(),
                data.fullName());
    }
}

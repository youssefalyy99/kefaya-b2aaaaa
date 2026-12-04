public class Receptionist extends User {

    public Receptionist(String userId, String username, String passwordHash, String fullName) {
        super(userId, username, passwordHash, fullName, Role.RECEPTIONIST);
    }

    public void registerPatient() {
        if (!hasPermission(Permission.BOOK_APPOINTMENT)) {
            throw new IllegalStateException("Not allowed to register patients");
        }
        System.out.println(getFullName() + " registered a patient");
    }
}

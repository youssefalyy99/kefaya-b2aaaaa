public class Accountant extends User {

    public Accountant(String userId, String username, String passwordHash, String fullName) {
        super(userId, username, passwordHash, fullName, Role.ACCOUNTANT);
    }

    public void recordPayment() {
        if (!hasPermission(Permission.RECORD_PAYMENT)) {
            throw new IllegalStateException("Not allowed to record payments");
        }
        System.out.println(getFullName() + " recorded a payment");
    }
}

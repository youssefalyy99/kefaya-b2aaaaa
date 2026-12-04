public class Pharmacist extends User {

    public Pharmacist(String userId, String username, String passwordHash, String fullName) {
        super(userId, username, passwordHash, fullName, Role.PHARMACIST);
    }

    public void dispense(){
        if (!hasPermission(Permission.DISPENSE_MEDICATION)) {
            throw new IllegalStateException("Not allowed to dispense medication");
        }
        
        System.out.println(getFullName() + " dispensed medication");
    }
}

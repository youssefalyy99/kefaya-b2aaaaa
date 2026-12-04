

public class Administrator extends User {

    public Administrator(String userId, String username, String passwordHash, String fullName) {
        super(userId, username, passwordHash, fullName, Role.ADMINISTRATOR);
    }

    public void manageSystem() { 
        if (!hasPermission(Permission.MANAGE_USERS)) {
            throw new IllegalStateException("Not allowed to manage the system");
        }
        
    }

}

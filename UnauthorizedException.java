package finalproject;

public class UnauthorizedException extends HospitalException {

    private final Permission requiredPermission;

    public UnauthorizedException(User user, Permission requiredPermission) {
        super("UNAUTHORIZED", (user == null ? "Unknown user" : user.getFullName()) + " is not allowed to perform this operation (" + requiredPermission + " required).");
        this.requiredPermission = requiredPermission;
    }

    public Permission getRequiredPermission() { return requiredPermission; }
}

package finalproject;

public abstract class User {
    private String userId;
    private String username;
    private String passwordHash;
    private String fullName;
    private Role role;
    private boolean active;

    protected User(String userId, String username, String passwordHash, String fullName, Role role) {
        this.userId = userId;
        this.username = username;
        this.passwordHash = passwordHash;
        this.fullName = fullName;
        this.role = role;
        this.active = true;
    }

    public boolean hasPermission(Permission permission) {
        return active && role.getPermissions().contains(permission);
    }

    public void deactivate() {
        this.active = false;
    }

    public String getUserId() { return userId; }
    public String getUsername() { return username; }
    public String getPasswordHash() { return passwordHash; }
    public String getFullName() { return fullName; }
    public Role getRole() { return role; }
    public boolean isActive() { return active; }
}
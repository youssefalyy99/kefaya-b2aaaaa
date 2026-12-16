package finalproject;

import java.util.Collections;
import java.util.EnumSet;
import java.util.Set;

public enum Role {
    ADMINISTRATOR(EnumSet.of(Permission.MANAGE_USERS, Permission.MANAGE_DEPARTMENTS, Permission.VIEW_REPORTS)),
    RECEPTIONIST(EnumSet.of(Permission.BOOK_APPOINTMENT, Permission.MANAGE_QUEUE)),
    DOCTOR(EnumSet.of(Permission.CONDUCT_CONSULTATION)),
    PHARMACIST(EnumSet.of(Permission.DISPENSE_MEDICATION)),
    ACCOUNTANT(EnumSet.of(Permission.RECORD_PAYMENT, Permission.VIEW_REPORTS));

    private final Set<Permission> permissions;

    Role(Set<Permission> permissions) {
        this.permissions = permissions;
    }

    public Set<Permission> getPermissions() {
        return Collections.unmodifiableSet(permissions);
    }
}
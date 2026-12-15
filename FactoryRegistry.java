import java.util.EnumMap;
import java.util.Map;

public class FactoryRegistry {
    private final Map<Role, UserFactory> factories = new EnumMap<>(Role.class);

    public FactoryRegistry() {
        factories.put(Role.DOCTOR,        new DoctorFactory());
        factories.put(Role.RECEPTIONIST,  new ReceptionistFactory());
        factories.put(Role.PHARMACIST,    new PharmacistFactory());
        factories.put(Role.ACCOUNTANT,    new AccountantFactory());
        factories.put(Role.ADMINISTRATOR, new AdministratorFactory());
    }

    public UserFactory get(Role role) {
        UserFactory factory = factories.get(role);
        if (factory == null) {
            throw new IllegalArgumentException("No factory registered for role: " + role);
        }
        return factory;
    }
}

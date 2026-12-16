package finalproject;

public class PersistenceException extends HospitalException {

    public PersistenceException(String userMessage, Throwable cause) {
        super("PERSISTENCE_ERROR", userMessage, cause);
    }
}

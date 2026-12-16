package finalproject;

public class ValidationException extends HospitalException {

    private final String field;

    public ValidationException(String field, String userMessage) {
        super("VALIDATION_ERROR", userMessage);
        this.field = field;
    }

    public String getField() { return field; }
}

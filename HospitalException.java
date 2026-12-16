package finalproject;


public abstract class HospitalException extends RuntimeException {

    private final String errorCode;
    private final String userMessage;

    protected HospitalException(String errorCode, String userMessage) {
        this(errorCode, userMessage, null);
    }

    protected HospitalException(String errorCode, String userMessage, Throwable cause) {
        super(errorCode + ": " + userMessage, cause);
        this.errorCode = errorCode;
        this.userMessage = userMessage;
    }

    public String getErrorCode() { return errorCode; }

    public String getUserMessage() { return userMessage; }
}

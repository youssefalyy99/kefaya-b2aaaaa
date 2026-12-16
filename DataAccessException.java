package finalproject;

/**
 * Thrown only for real failures of the data source (file cannot be read,
 * saved, or contains broken data). It is NOT used for normal validation.
 * Services catch it and turn it into Result.fail("...").
 */
public class DataAccessException extends RuntimeException {

    public DataAccessException(String message, Throwable cause) {
        super(message, cause);
    }

    public DataAccessException(String message) {
        super(message);
    }
}
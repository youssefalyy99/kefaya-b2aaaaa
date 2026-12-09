package finalproject;

public class Result<T> {

    private boolean success;
    private T value;
    private String message;

    private Result(boolean success, T value, String message) {
        this.success = success;
        this.value = value;
        this.message = message;
    }

    public static <T> Result<T> ok(T value) {
        return new Result<>(true, value, "OK");
    }

    public static <T> Result<T> fail(String message) {
        return new Result<>(false, null, message);
    }

    public boolean isSuccess() {
        return success;
    }

    public T getValue() {
        return value;
    }

    public String getMessage() {
        return message;
    }
}
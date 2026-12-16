package finalproject;

public class InvalidStateTransitionException extends HospitalException {

    private final String fromState;
    private final String action;

    public InvalidStateTransitionException(String fromState, String action) {
        super("INVALID_STATE_TRANSITION", "Cannot " + action + " when the status is " + fromState + ".");
        this.fromState = fromState;
        this.action = action;
    }

    public InvalidStateTransitionException(AppointmentStatus from, String action) {
        this(from.name(), action);
    }

    public String getFromState() { return fromState; }
    public String getAction() { return action; }
}

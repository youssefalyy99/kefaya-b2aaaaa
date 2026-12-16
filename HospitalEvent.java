package finalproject;

import java.time.LocalDateTime;


public abstract class HospitalEvent {

    private final LocalDateTime occurredAt = LocalDateTime.now();

    public LocalDateTime getOccurredAt() { return occurredAt; }

    public abstract String describe();
}

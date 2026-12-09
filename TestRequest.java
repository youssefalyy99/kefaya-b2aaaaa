package finalproject;

import java.time.LocalDateTime;

/*requested by a doctor during a consultation. */
public class TestRequest {

    private final String testId;
    private final String testName;
    private final LocalDateTime requestedAt;
    private TestStatus status;
    private String result;   // filled when COMPLETED

    public TestRequest(String testId, String testName, LocalDateTime requestedAt) {
        this.testId = testId;
        this.testName = testName;
        this.requestedAt = requestedAt;
        this.status = TestStatus.REQUESTED;
    }

    public boolean canMoveTo(TestStatus next) {
        switch (status) {
            case REQUESTED:
                return next == TestStatus.IN_PROGRESS || next == TestStatus.CANCELLED;
            case IN_PROGRESS:
                return next == TestStatus.COMPLETED || next == TestStatus.CANCELLED;
            default:
                return false; 
        }
    }

    public boolean start() {
        return moveTo(TestStatus.IN_PROGRESS);
    }

    public boolean complete(String result) {
        if (result == null || result.trim().isEmpty()) {
            return false;
        }
        if (!moveTo(TestStatus.COMPLETED)) {
            return false;
        }
        this.result = result.trim();
        return true;
    }

    public boolean cancel() {
        return moveTo(TestStatus.CANCELLED);
    }

    private boolean moveTo(TestStatus next) {
        if (!canMoveTo(next)) {
            return false;
        }
        status = next;
        return true;
    }

    public String getTestId() { return testId; }
    public String getTestName() { return testName; }
    public LocalDateTime getRequestedAt() { return requestedAt; }
    public TestStatus getStatus() { return status; }
    public String getResult() { return result; }

    @Override
    public String toString() {
        return testId + " - " + testName + " [" + status + "]";
    }
}

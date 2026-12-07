import java.time.DayOfWeek;
import java.time.LocalTime;

public final class WorkingSchedule {
    private final DayOfWeek dayOfWeek;
    private final LocalTime startTime;
    private final LocalTime endTime;

    public WorkingSchedule(DayOfWeek dayOfWeek, LocalTime startTime, LocalTime endTime) {
        if (dayOfWeek == null) {
            throw new IllegalArgumentException("Day of week is required.");
        }
        if (startTime == null || endTime == null) {
            throw new IllegalArgumentException("Start time and end time are required.");
        }
        if (!startTime.isBefore(endTime)) {
            throw new IllegalArgumentException("Start time must be before end time.");
        }
        this.dayOfWeek = dayOfWeek;
        this.startTime = startTime;
        this.endTime = endTime;
    }

    // hal el ma3ad gowa mwa3eed el 3amal????
    public boolean covers(LocalTime time) {
        if (time == null){ return false; }
        return !time.isBefore(startTime) && time.isBefore(endTime);
    }


    // hal fy clash fy el mawa3eed wala la2???
    public boolean overlaps(WorkingSchedule other) {
        if(other == null || dayOfWeek != other.dayOfWeek){
            return false;}
        return startTime.isBefore(other.endTime) && other.startTime.isBefore(endTime);
    }

    public DayOfWeek getDayOfWeek(){return dayOfWeek;}
    public LocalTime getStartTime(){return startTime;}
    public LocalTime getEndTime(){return endTime;}

    @Override
    public String toString() {return dayOfWeek + " " + startTime + "-" + endTime;}
}
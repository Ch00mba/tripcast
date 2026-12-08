import java.time.LocalDate;
import java.time.temporal.ChronoUnit;

public record Trip(String city, LocalDate start, LocalDate end) {
    public long lengthInDays() {
        return ChronoUnit.DAYS.between(start, end) + 1;
    }

    public boolean isWeekendTrip(){
        if (lengthInDays() <= 3) { // can be simplified but left whole for knowledge purposes
            return true;
        } else {
            return false;
        }

    }

    public Trip{
        if (end.isBefore(start)){
            throw new IllegalArgumentException("End date cannot be before start date");
        }

    }
}



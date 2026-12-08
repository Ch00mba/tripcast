import java.time.LocalDate;
import java.time.temporal.ChronoUnit;

public record Trip(String city, LocalDate start, LocalDate end) {
    public long lengthInDays() {
        return ChronoUnit.DAYS.between(start, end) + 1;
    }

    public boolean isWeekendTrip(){
        return lengthInDays() <= 3;

    }

    public Trip{
        if (end.isBefore(start)){
            throw new IllegalArgumentException("End date cannot be before start date");
        }

    }
}



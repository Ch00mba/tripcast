import java.time.LocalDate;
import java.util.Comparator;
import java.util.List;
import java.util.ArrayList;

public class Main {
    public static void main(String[] args) {
        List<Trip> trips = new ArrayList<>(List.of(
                new Trip("Paris", LocalDate.of(2027, 3, 1), LocalDate.of(2027, 3, 3)),
                new Trip("Rome", LocalDate.of(2027, 4, 10), LocalDate.of(2027, 4, 17)),
                new Trip("Cardiff", LocalDate.of(2027, 5, 2), LocalDate.of(2027, 5, 2)),
                new Trip("Madrid", LocalDate.of(2027, 3, 3), LocalDate.of(2027, 2, 2))
        ));

        for (Trip trip : trips) {
            System.out.println(trip.city() + " is " + trip.lengthInDays() + " days");
        }

        for (Trip trip : trips) {
            if (trip.lengthInDays() > 3) {
                System.out.println(trip.city() + " is " + trip.lengthInDays() + " days");
            }
        }

        for (Trip trip : trips) {
            System.out.println(trip.isWeekendTrip());
        }

        trips.sort(Comparator.comparing(Trip::start).reversed());
        for (Trip trip : trips) {
            System.out.println(trip.city() + " is " + trip.lengthInDays() + " days");
        }
    }
}
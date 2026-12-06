package LLD.bookmyshow;

import java.util.HashMap;
import java.util.List;
import java.util.Map;

public class Main {
    public static void main(String[] args) {
        Screen screen = new Screen(1, List.of(new Seat(1,SeatType.PLATINUM),
                new Seat(2, SeatType.GOLD)));
        Map<SeatType, Integer> prices =
                Map.of(SeatType.SILVER, 200, SeatType.GOLD, 300, SeatType.PLATINUM, 500);

        Show show = new Show(screen, System.currentTimeMillis(), "Ramayana",prices);

        Cinema cinema = new Cinema("PVR","Pune");
        cinema.screenList.add(screen);
        cinema.showList.add(show);

        CinemaCatalog cinemaCatalog = new CinemaCatalog();
        cinemaCatalog.addCinema(cinema);

        List<Show> found =  cinemaCatalog.searchShow("Pune","PVR");
        Show s1 = found.get(0);
        BookingService bookingService = new BookingService(new UpiPayment());
        System.out.println(bookingService.book(s1,List.of(1,2),1));
        System.out.println(bookingService.book(s1,List.of(1),2));

    }
}

package LLD.bookmyshow;

import java.util.ArrayList;
import java.util.List;

public class Screen {
    int screenId;
    List<Seat> seatList;

    public Screen( int screenId, List<Seat> seatList) {
        this.seatList = seatList;
        this.screenId = screenId;
    }
}

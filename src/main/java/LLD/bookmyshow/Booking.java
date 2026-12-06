package LLD.bookmyshow;

import java.util.List;

public class Booking {
    final int userId;
    final Show show;
    List<Integer> seatList;
    BookingStatus bookingStatus;

    public Booking(int userId, Show show, List<Integer> seatList, BookingStatus bookingStatus) {
        this.userId = userId;
        this.show = show;
        this.seatList = seatList;
        this.bookingStatus = bookingStatus;
    }

    @Override
    public String toString() {
        return "Booking{" +
                "userId=" + userId +
                ", show=" + show +
                ", seatList=" + seatList +
                ", bookingStatus=" + bookingStatus +
                '}';
    }
}

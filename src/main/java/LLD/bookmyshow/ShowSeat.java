package LLD.bookmyshow;

public class ShowSeat {
    Seat seat;
    SeatStatus seatStatus = SeatStatus.AVAILABLE;
    int lockedBy;
    long lockExpiry;

    public ShowSeat(Seat seat) {
        this.seat = seat;
    }

    boolean isFree(long now)
    {
        return (seatStatus == SeatStatus.AVAILABLE || (seatStatus == SeatStatus.LOCKED &&
                now>=lockExpiry));
    }

    boolean isHeldBy(int userId, long now)
    {
        return lockedBy==userId && seatStatus == SeatStatus.LOCKED && now < lockExpiry;
    }
}

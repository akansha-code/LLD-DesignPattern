package LLD.bookmyshow;

import java.util.HashMap;
import java.util.List;
import java.util.Map;

public class Show {
    private static final long LOCK_MILLIS = 10*60*1000;
    String movie;
    long startTime;
    private final Map<SeatType, Integer> prices ;
    private final HashMap<Integer, ShowSeat> showSeatHashMap = new HashMap<>();

    public Show(Screen screen, long startTime, String movie, Map<SeatType, Integer> prices) {
        this.prices = prices;
        this.startTime = startTime;
        this.movie = movie;
        for(Seat s: screen.seatList)
        {
            showSeatHashMap.put(s.seatId, new ShowSeat(s));
        }

    }

    synchronized boolean lockSeat(List<Integer> seatIds, int userId)
    {
        long now = System.currentTimeMillis();
        for(int id: seatIds)
        {
            ShowSeat s = showSeatHashMap.get(id);
            if(!s.isFree(now))
            {
                return false;
            }
        }
        for(int id: seatIds)
        {
            ShowSeat s =showSeatHashMap.get(id);
            s.seatStatus = SeatStatus.LOCKED;
            s.lockedBy = userId;
            s.lockExpiry = now+LOCK_MILLIS;
        }
        return true;
    }

    synchronized boolean confirmSeat(List<Integer> ids, int userId)
    {
        long now = System.currentTimeMillis();
        for(int id: ids)
        {
            if(!(showSeatHashMap.get(id).isHeldBy(userId, now)))
            {
                return false;
            }
        }
        for(int id: ids)
        {
            showSeatHashMap.get(id).seatStatus = SeatStatus.BOOKED;
        }
        return true;
    }

    synchronized void releaseSeat(List<Integer> ids, int userId)
    {
        for(int id: ids)
        {
            ShowSeat s =showSeatHashMap.get(id);
            if(s.seatStatus==SeatStatus.LOCKED && s.lockedBy == userId)
            {
                s.seatStatus = SeatStatus.AVAILABLE;
            }
        }
    }

    int totalPrice(List<Integer> ids)
    {
        int price = 0;
        for(int id: ids) {
            ShowSeat s = showSeatHashMap.get(id);
            price += prices.get(s.seat.seatType);
        }
        return price;
    }
}

package LLD.bookmyshow;

import java.util.List;

public class BookingService {
    final PaymentStrategy paymentStrategy;

    public BookingService(PaymentStrategy paymentStrategy) {
        this.paymentStrategy = paymentStrategy;
    }

    Booking book(Show show, List<Integer> seatIds, int userId )
    {
        if(!show.lockSeat(seatIds,userId))
        {
            return new Booking(userId,show,seatIds,BookingStatus.FAILED);
        }
        int amount = show.totalPrice(seatIds);
        boolean pay =false;
        try
        {
            pay = paymentStrategy.pay(userId,amount);
        }
        finally {
            if(!pay)
            {
                show.releaseSeat(seatIds,userId);
            }
        }
        if(!pay)
        {
            return new Booking(userId, show, seatIds, BookingStatus.FAILED);
        }
        if(!show.confirmSeat(seatIds,userId))
        {
            show.releaseSeat(seatIds,userId);
            paymentStrategy.refund(userId, amount);
            return new Booking(userId, show, seatIds, BookingStatus.FAILED);
        }

        return new Booking(userId,show, seatIds, BookingStatus.CONFIRMED);
    }
}

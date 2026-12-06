package LLD.bookmyshow;

public class UpiPayment implements PaymentStrategy{

    @Override
    public boolean pay(int userId, int amount) {
        System.out.println("User "+userId+" Paid "+amount);
        return true;
    }

    @Override
    public void refund(int userId, int amount) {
        System.out.println("User "+userId+" refunded with "+amount);
    }
}

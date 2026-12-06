package LLD.bookmyshow;

public interface PaymentStrategy {
    boolean pay(int userId, int amount);
    void refund(int userId, int amount);
}

package org.example.adapter;

public class Main {
    public static void main(String[] args) {
        PaymentClient paymentClient = new PaymentClient(new RazorPayAdapter());
        paymentClient.makePayment(100, 1);
    }
}

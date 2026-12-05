package org.example.adapter;

public class PaymentClient {

    PaymentService paymentService;
    PaymentClient(PaymentService paymentService)
    {
        this.paymentService = paymentService;
    }
    public void makePayment(int amount, int customerId)
    {
        String result = paymentService.pay(amount, customerId);
        if(result.equals("SUCCESS"))
            System.out.println( "Payment done");
        else
            System.out.println("Payment failed");;

    }
}

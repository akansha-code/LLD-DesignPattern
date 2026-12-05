package org.example.adapter;

public class PaypalAdapter implements PaymentService{
    PaypalGateway paypalGateway;

    public PaypalAdapter()
    {
        paypalGateway = new PaypalGateway();
    }

    @Override
    public String pay(int amount, int customerid) {
        int done = paypalGateway.doTransaction(Double.valueOf(amount), Double.valueOf(customerid));
        if(done == 1)
            return "SUCCESS";
        return "FAIL";
    }
}

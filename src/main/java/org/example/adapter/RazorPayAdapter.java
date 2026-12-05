package org.example.adapter;

public class RazorPayAdapter implements PaymentService{
    RazorPayGateway razorPayGateway;

    public RazorPayAdapter()
    {
         razorPayGateway = new RazorPayGateway();
    }

    @Override
    public String pay(int amount, int customerid)
    {
        boolean trx = razorPayGateway.perfromTrx(Double.valueOf(amount), Integer.toString(customerid));
        if(trx)
            return "SUCCESS";
        return "FAIL";
    }
}

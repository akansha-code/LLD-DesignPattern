package org.example.chainofresponsibility;

public class CustomerExecutive implements CustomerSupportHandler{
    CustomerSupportHandler handler;

    public CustomerExecutive(CustomerSupportHandler handler) {
        this.handler = handler;
    }

    @Override
    public void handle(Issue issue) {
        if(issue.getPriority().equals("LEVEL2"))
        {
            System.out.println("customer executive resolved issue");
            issue.setStatus("SUCCESS");
        }
        else {
            handler.handle(issue);
        }
    }
}

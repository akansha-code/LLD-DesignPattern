package org.example.chainofresponsibility;

public class Client {

    CustomerSupportHandler handler;

    public Client(CustomerSupportHandler handler) {
        this.handler = handler;
    }

    void raiseIssue(Issue issue)
    {
        handler.handle(issue);
    }

}

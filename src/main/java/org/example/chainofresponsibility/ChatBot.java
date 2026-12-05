package org.example.chainofresponsibility;

public class ChatBot implements CustomerSupportHandler{
    CustomerSupportHandler handler;

    public ChatBot(CustomerSupportHandler handler) {
        this.handler = handler;
    }


    @Override
    public void handle(Issue issue) {
        if(issue.getPriority().equals("LEVEL1"))
        {
            System.out.println("chatBot resolved issue");
            issue.setStatus("SUCCESS");
        }
        else {
            handler.handle(issue);
        }
    }
}

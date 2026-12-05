package org.example.chainofresponsibility;

public class TechTeam implements CustomerSupportHandler{
    CustomerSupportHandler handler;

    @Override
    public void handle(Issue issue) {
        if(issue.getPriority().equals("LEVEL3"))
        {
            System.out.println("techteam resolved issue");
            issue.setStatus("SUCCESS");
        }
    }
}

package org.example.chainofresponsibility;

public class Main {
    public static void main(String[] args) {
        Client client = new Client(new ChatBot(new CustomerExecutive(new TechTeam())));
        client.raiseIssue(new Issue("LEVEL3","INITIATED"));
    }
}

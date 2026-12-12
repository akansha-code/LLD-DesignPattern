package org.example.coffemachine;

public class Water implements Beverage{
    @Override
    public String getDescription() {
        return "Added water";
    }

    @Override
    public int cost() {
        return 20;
    }
}

package org.example.decorator;

public class MargheritaPizza implements Pizza{
    @Override
    public String getDescription() {
        return " Making Marg pizza";
    }

    @Override
    public int getCost() {
        return 200;
    }
}

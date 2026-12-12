package org.example.coffemachine;

public class Milk extends AddOn {

    Milk(Beverage b)
    {
        super(b);
    }
    @Override
    public String getDescription() {
        return "ADD Milk"+ beverage.getDescription();
    }

    @Override
    public int cost() {
        return beverage.cost()+30;
    }
}

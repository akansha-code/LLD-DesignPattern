package org.example.decorator;

public class CheezePizza extends PizzaDecorator {

    public CheezePizza(Pizza pizza) {
        super(pizza);
    }

    @Override
    public String getDescription() {
        return pizza.getDescription()+" adding cheeze";
    }

    @Override
    public int getCost() {
        return pizza.getCost()+50;
    }
}

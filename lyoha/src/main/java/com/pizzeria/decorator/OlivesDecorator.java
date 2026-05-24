package com.pizzeria.decorator;

import com.pizzeria.model.PizzaComponent;


public class OlivesDecorator extends PizzaDecorator {
    private static final double PRICE = 40;

    public OlivesDecorator(PizzaComponent pizza) {
        super(pizza);
    }

    @Override
    public String getDescription() {
        return pizza.getDescription() + ", Оливки";
    }

    @Override
    public double getPrice() {
        return pizza.getPrice() + PRICE;
    }
}

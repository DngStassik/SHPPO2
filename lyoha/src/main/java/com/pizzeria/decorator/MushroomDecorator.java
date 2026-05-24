package com.pizzeria.decorator;

import com.pizzeria.model.PizzaComponent;


public class MushroomDecorator extends PizzaDecorator {
    private static final double PRICE = 60;

    public MushroomDecorator(PizzaComponent pizza) {
        super(pizza);
    }

    @Override
    public String getDescription() {
        return pizza.getDescription() + ", Грибы";
    }

    @Override
    public double getPrice() {
        return pizza.getPrice() + PRICE;
    }
}

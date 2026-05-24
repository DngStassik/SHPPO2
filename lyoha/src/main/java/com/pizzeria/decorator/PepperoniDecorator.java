package com.pizzeria.decorator;

import com.pizzeria.model.PizzaComponent;


public class PepperoniDecorator extends PizzaDecorator {
    private static final double PRICE = 80;

    public PepperoniDecorator(PizzaComponent pizza) {
        super(pizza);
    }

    @Override
    public String getDescription() {
        return pizza.getDescription() + ", Пепперони";
    }

    @Override
    public double getPrice() {
        return pizza.getPrice() + PRICE;
    }
}

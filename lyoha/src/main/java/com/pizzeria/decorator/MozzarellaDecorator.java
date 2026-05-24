package com.pizzeria.decorator;

import com.pizzeria.model.PizzaComponent;


public class MozzarellaDecorator extends PizzaDecorator {
    private static final double PRICE = 50;

    public MozzarellaDecorator(PizzaComponent pizza) {
        super(pizza);
    }

    @Override
    public String getDescription() {
        return pizza.getDescription() + ", Моцарелла";
    }

    @Override
    public double getPrice() {
        return pizza.getPrice() + PRICE;
    }
}

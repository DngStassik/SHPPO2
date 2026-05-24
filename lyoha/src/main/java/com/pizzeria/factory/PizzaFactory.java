package com.pizzeria.factory;

import com.pizzeria.model.PizzaComponent;


public abstract class PizzaFactory {
    public abstract PizzaComponent createPizza();

    public PizzaComponent orderPizza() {
        PizzaComponent pizza = createPizza();
        System.out.println("Пицца создана: " + pizza.getDescription());
        return pizza;
    }
}

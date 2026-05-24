package com.pizzeria.factory;

import com.pizzeria.model.BasePizza;
import com.pizzeria.model.PizzaComponent;


public class FourCheesesPizzaFactory extends PizzaFactory {
    @Override
    public PizzaComponent createPizza() {
        return new BasePizza("Четыре сыра", 450);
    }
}

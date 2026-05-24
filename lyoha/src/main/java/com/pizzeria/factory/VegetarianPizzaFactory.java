package com.pizzeria.factory;

import com.pizzeria.model.BasePizza;
import com.pizzeria.model.PizzaComponent;


public class VegetarianPizzaFactory extends PizzaFactory {
    @Override
    public PizzaComponent createPizza() {
        return new BasePizza("Овощная", 280);
    }
}

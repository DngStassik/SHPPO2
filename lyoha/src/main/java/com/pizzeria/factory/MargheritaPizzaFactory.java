package com.pizzeria.factory;

import com.pizzeria.model.BasePizza;
import com.pizzeria.model.PizzaComponent;


public class MargheritaPizzaFactory extends PizzaFactory {
    @Override
    public PizzaComponent createPizza() {
        return new BasePizza("Маргарита", 300);
    }
}

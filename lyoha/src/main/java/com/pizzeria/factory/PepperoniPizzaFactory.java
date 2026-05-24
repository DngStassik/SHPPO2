package com.pizzeria.factory;

import com.pizzeria.model.BasePizza;
import com.pizzeria.model.PizzaComponent;


public class PepperoniPizzaFactory extends PizzaFactory {
    @Override
    public PizzaComponent createPizza() {
        return new BasePizza("Пепперони", 400);
    }
}

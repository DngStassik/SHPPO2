package com.pizzeria.pricing;

import com.pizzeria.model.PizzaComponent;
import java.util.List;

public interface PricingStrategy {
    double calculatePrice(List<PizzaComponent> pizzas);
    String getStrategyName();
}

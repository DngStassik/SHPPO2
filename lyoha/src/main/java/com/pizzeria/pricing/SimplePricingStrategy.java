package com.pizzeria.pricing;

import com.pizzeria.model.PizzaComponent;
import java.util.List;

public class SimplePricingStrategy implements PricingStrategy {
    @Override
    public double calculatePrice(List<PizzaComponent> pizzas) {
        return pizzas.stream()
                .mapToDouble(PizzaComponent::getPrice)
                .sum();
    }

    @Override
    public String getStrategyName() {
        return "Простое ценообразование";
    }
}

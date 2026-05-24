package com.pizzeria.pricing;

import com.pizzeria.model.PizzaComponent;
import java.util.List;

public class BulkDiscountPricingStrategy implements PricingStrategy {
    private double basePrice;
    private double discountThreshold; 
    private double discountPercent;

    public BulkDiscountPricingStrategy(double discountThreshold, double discountPercent) {
        this.discountThreshold = discountThreshold;
        this.discountPercent = discountPercent;
    }

    @Override
    public double calculatePrice(List<PizzaComponent> pizzas) {
        double totalPrice = pizzas.stream()
                .mapToDouble(PizzaComponent::getPrice)
                .sum();

        if (pizzas.size() >= discountThreshold) {
            double discount = totalPrice * (discountPercent / 100.0);
            System.out.println("Скидка за оптовый заказ: -" + discount + " (" + discountPercent + "%)");
            return totalPrice - discount;
        }

        return totalPrice;
    }

    @Override
    public String getStrategyName() {
        return "Оптовое ценообразование (скидка от " + (int)discountThreshold + " пицц)";
    }
}

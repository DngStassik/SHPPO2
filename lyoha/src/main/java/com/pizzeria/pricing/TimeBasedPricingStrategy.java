package com.pizzeria.pricing;

import com.pizzeria.model.PizzaComponent;
import java.time.LocalTime;
import java.util.List;

public class TimeBasedPricingStrategy implements PricingStrategy {
    private int peakHourStart;
    private int peakHourEnd;
    private double peakHourMultiplier;

    public TimeBasedPricingStrategy(int peakHourStart, int peakHourEnd, double peakHourMultiplier) {
        this.peakHourStart = peakHourStart;
        this.peakHourEnd = peakHourEnd;
        this.peakHourMultiplier = peakHourMultiplier;
    }

    @Override
    public double calculatePrice(List<PizzaComponent> pizzas) {
        double basePrice = pizzas.stream()
                .mapToDouble(PizzaComponent::getPrice)
                .sum();

        LocalTime now = LocalTime.now();
        int currentHour = now.getHour();

        if (currentHour >= peakHourStart && currentHour < peakHourEnd) {
            double surcharge = basePrice * (peakHourMultiplier - 1);
            System.out.println(" Надбавка за пиковое время: +" + surcharge + " (" + ((peakHourMultiplier - 1) * 100) + "%)");
            return basePrice * peakHourMultiplier;
        }

        return basePrice;
    }

    @Override
    public String getStrategyName() {
        return "Ценообразование по времени суток";
    }
}

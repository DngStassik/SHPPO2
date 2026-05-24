package com.pizzeria.discount;

import com.pizzeria.model.Order;

public class MinPizzaCountCondition implements PromocodeCondition {
    private int minCount;

    public MinPizzaCountCondition(int minCount) {
        this.minCount = minCount;
    }

    @Override
    public boolean isSatisfied(Order order) {
        return order.getPizzas().size() >= minCount;
    }

    @Override
    public String getDescription() {
        return "Минимум " + minCount + " пицц в заказе";
    }
}

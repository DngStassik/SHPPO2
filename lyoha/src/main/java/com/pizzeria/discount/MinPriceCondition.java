package com.pizzeria.discount;

import com.pizzeria.model.Order;

public class MinPriceCondition implements PromocodeCondition {
    private double minPrice;

    public MinPriceCondition(double minPrice) {
        this.minPrice = minPrice;
    }

    @Override
    public boolean isSatisfied(Order order) {
        return order.getTotalPrice() >= minPrice;
    }

    @Override
    public String getDescription() {
        return "Минимальный заказ " + minPrice + " руб";
    }
}

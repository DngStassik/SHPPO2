package com.pizzeria.discount;

import com.pizzeria.model.Order;

public class NoCondition implements PromocodeCondition {
    @Override
    public boolean isSatisfied(Order order) {
        return true;
    }

    @Override
    public String getDescription() {
        return "Без условий";
    }
}

package com.pizzeria.discount;

import com.pizzeria.model.Order;

public interface PromocodeCondition {
    boolean isSatisfied(Order order);
    String getDescription();
}

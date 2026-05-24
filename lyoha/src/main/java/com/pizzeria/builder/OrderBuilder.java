package com.pizzeria.builder;

import com.pizzeria.model.Order;
import com.pizzeria.model.PizzaComponent;
import com.pizzeria.decorator.*;
import com.pizzeria.factory.*;

public class OrderBuilder {
    private String orderId;
    private String customerName;
    private String deliveryAddress;
    private PizzaComponent currentPizza;
    private Order order;

    public OrderBuilder(String orderId, String customerName, String deliveryAddress) {
        this.orderId = orderId;
        this.customerName = customerName;
        this.deliveryAddress = deliveryAddress;
        this.order = new Order(orderId, customerName, deliveryAddress);
    }

    public OrderBuilder addMargherita() {
        PizzaFactory factory = new MargheritaPizzaFactory();
        this.currentPizza = factory.createPizza();
        return this;
    }

    public OrderBuilder addPepperoni() {
        PizzaFactory factory = new PepperoniPizzaFactory();
        this.currentPizza = factory.createPizza();
        return this;
    }

    public OrderBuilder addVegetarian() {
        PizzaFactory factory = new VegetarianPizzaFactory();
        this.currentPizza = factory.createPizza();
        return this;
    }

    public OrderBuilder addFourCheeses() {
        PizzaFactory factory = new FourCheesesPizzaFactory();
        this.currentPizza = factory.createPizza();
        return this;
    }

    public OrderBuilder withMozzarella() {
        if (currentPizza != null) {
            currentPizza = new MozzarellaDecorator(currentPizza);
        }
        return this;
    }

    public OrderBuilder withPepperoni() {
        if (currentPizza != null) {
            currentPizza = new PepperoniDecorator(currentPizza);
        }
        return this;
    }

    public OrderBuilder withMushrooms() {
        if (currentPizza != null) {
            currentPizza = new MushroomDecorator(currentPizza);
        }
        return this;
    }

    public OrderBuilder withOlives() {
        if (currentPizza != null) {
            currentPizza = new OlivesDecorator(currentPizza);
        }
        return this;
    }

    public OrderBuilder finalizePizza() {
        if (currentPizza != null) {
            order.addPizza(currentPizza);
            this.currentPizza = null;
        }
        return this;
    }

    public Order build() {
        return order;
    }
}

package com.pizzeria.components;

import com.pizzeria.model.PizzaComponent;
import java.util.ArrayList;
import java.util.List;


public class CustomPizza implements PizzaComponent {
    private String name;
    private double basePrice;
    private List<PizzaIngredient> ingredients;
    private PizzaDough dough;
    private PizzaSauce sauce;

    public CustomPizza(String name, double basePrice) {
        this.name = name;
        this.basePrice = basePrice;
        this.ingredients = new ArrayList<>();
        this.dough = null;
        this.sauce = null;
    }

    public void addIngredient(PizzaIngredient ingredient) {
        if (ingredient != null) {
            this.ingredients.add(ingredient);
        }
    }

    public List<PizzaIngredient> getIngredients() {
        return new ArrayList<>(ingredients);
    }

    public void clearIngredients() {
        ingredients.clear();
    }

    @Override
    public String getDescription() {
        StringBuilder sb = new StringBuilder();
        sb.append(name).append(" (");
        
        if (ingredients.isEmpty()) {
            sb.append("без ингредиентов");
        } else {
            for (int i = 0; i < ingredients.size(); i++) {
                if (i > 0) sb.append(", ");
                sb.append(ingredients.get(i).getName());
            }
        }
        sb.append(")");
        
        return sb.toString();
    }

    @Override
    public double getPrice() {
        double total = basePrice;
        if (dough != null) {
            total += dough.getPrice();
        }
        if (sauce != null) {
            total += sauce.getPrice();
        }
        for (PizzaIngredient ingredient : ingredients) {
            total += ingredient.getPrice();
        }
        return total;
    }

    public String getName() {
        return name;
    }

    public int getIngredientCount() {
        return ingredients.size();
    }

    public void setDough(PizzaDough dough) {
        this.dough = dough;
    }

    public PizzaDough getDough() {
        return dough;
    }

    public void setSauce(PizzaSauce sauce) {
        this.sauce = sauce;
    }

    public PizzaSauce getSauce() {
        return sauce;
    }
}

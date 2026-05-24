package com.pizzeria.config;

import com.pizzeria.auth.*;
import com.pizzeria.model.*;
import com.pizzeria.pricing.*;
import com.pizzeria.components.*;
import com.pizzeria.discount.*;
import com.pizzeria.singleton.DiscountSystem;
import com.pizzeria.aop.*;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.context.annotation.EnableAspectJAutoProxy;
import org.springframework.context.annotation.Scope;
import org.springframework.context.annotation.ComponentScan;


@Configuration
@EnableAspectJAutoProxy
@ComponentScan(basePackages = {"com.pizzeria.config", "com.pizzeria.aop"})
public class SpringConfig {


    @Bean
    public AuthenticationService authenticationService() {
        return new AuthenticationService();
    }


    @Bean
    public DiscountSystem discountSystem() {
        return DiscountSystem.getInstance();
    }

    @Bean
    public DiscountManager discountManager() {
        return new DiscountManager();
    }

    @Bean
    public PricingStrategy pricingStrategy() {
        return new SimplePricingStrategy();
    }

    @Bean
    public IngredientManager ingredientManager() {
        return new IngredientManager();
    }

    @Bean
    public BeverageManager beverageManager() {
        return new BeverageManager();
    }

    @Bean
    public DoughManager doughManager() {
        return new DoughManager();
    }

    @Bean
    public SauceManager sauceManager() {
        return new SauceManager();
    }

    @Bean
    public PizzaMenu pizzaMenu() {
        return new PizzaMenu();
    }


    @Bean
    public OrderService orderService(DiscountManager discountManager, PricingStrategy pricingStrategy) {
        return new OrderService(discountManager, pricingStrategy);
    }

    @Bean
    public ComponentService componentService(IngredientManager ingredientManager,
                                            BeverageManager beverageManager,
                                            DoughManager doughManager) {
        return new ComponentService(ingredientManager, beverageManager, doughManager);
    }

    @Bean
    public UserService userService(AuthenticationService authenticationService) {
        return new UserService(authenticationService);
    }


    @Bean
    public LoggingAspect loggingAspect() {
        return new LoggingAspect();
    }


    @Bean
    @Scope("prototype")
    public Order order() {
        return new Order(java.util.UUID.randomUUID().toString(), "", "");
    }
}

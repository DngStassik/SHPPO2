package com.pizzeria.payment;


public class ExternalCardPaymentService implements CardPaymentGateway {
    @Override
    public void chargeCard(String cardNumber, double amount) {
        System.out.println("   Снятие " + amount + " руб. с карты ****" + cardNumber.substring(cardNumber.length() - 4));
    }

    @Override
    public boolean isSuccessful() {
        return Math.random() > 0.1; 
    }
}

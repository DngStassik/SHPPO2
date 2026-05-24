package com.pizzeria.payment;


public class CardPaymentAdapter implements PaymentProcessor {
    private CardPaymentGateway gateway;
    private String cardNumber;

    public CardPaymentAdapter(String cardNumber) {
        this.gateway = new ExternalCardPaymentService();
        this.cardNumber = cardNumber;
    }

    @Override
    public boolean processPayment(double amount) {
        System.out.println("Оплата картой: " + amount + " руб.");
        gateway.chargeCard(cardNumber, amount);
        boolean success = gateway.isSuccessful();
        if (success) {
            System.out.println("   Платеж успешно обработан");
        } else {
            System.out.println("   Ошибка при обработке платежа");
        }
        return success;
    }

    @Override
    public String getPaymentType() {
        return "Карта";
    }
}

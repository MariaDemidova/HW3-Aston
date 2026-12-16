package org.example.payment;

public class CardTapStrategy implements BarPaymentStrategy{
    @Override
    public void pay(double amount) {
        System.out.println("Оплата " + amount + " руб. картой через терминал");
    }
}

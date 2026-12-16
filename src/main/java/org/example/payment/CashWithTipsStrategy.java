package org.example.payment;

public class CashWithTipsStrategy implements BarPaymentStrategy{
    private final double tips;

    public CashWithTipsStrategy(double tips) {
        if (tips < 0) {
            throw new IllegalArgumentException("Чаевые не могут быть отрицательными.");
        }
        this.tips = tips;
    }
    @Override
    public void pay(double amount) {
        System.out.println("Оплата наличными: " + amount + " руб. за напиток + " + tips + " руб. на чай бармену!");
    }
}

package org.example;

import org.example.decorator.DoubleShotDecorator;
import org.example.decorator.SmokePresentationDecortor;
import org.example.dispatch.BarDispatcherProxy;
import org.example.dispatch.BarOrderDispatcher;
import org.example.dispatch.KitchenPrinterAdapter;
import org.example.dispatch.OldKitchenPrinter;
import org.example.model.Cocktail;
import org.example.model.Drinkable;
import org.example.model.Guest;
import org.example.payment.BarCashier;
import org.example.payment.CashWithTipsStrategy;
import org.example.validation.AgeCheckHandler;
import org.example.validation.BarCheckHandler;
import org.example.validation.SobrietyCheckHandler;
import org.example.validation.WalletCheckerHandler;

public class Main {

    public static void main(String[] args) {
        Guest guest = new Guest("Петро", 25, 3000.0, false);
        System.out.println("Гость зашел в бар: " + guest + "\n");

        System.out.println("====1. Builder: сборка коктейля====");
        Cocktail baseDrink = new Cocktail.Builder("Кровавая Мэри", 650)
                .addIngredient("Водка")
                .addIngredient("Томатный сок")
                .addIngredient("Лимонный сок")
                .addIngredient("Соус табаско")
                .setIceType("Крупный куб")
                .setGarnish("Трубочка с зонтиком")
                .build();
        System.out.println("Базовый напиток: " + baseDrink.getDescription() + " | Цена: " + baseDrink.getCost() + " руб.\n");

        System.out.println("====2. DECORATOR: Апгрейт напитка ====");
        Drinkable finalDrink = new SmokePresentationDecortor(new DoubleShotDecorator(baseDrink));
        System.out.println("Итог в шейкере: " + finalDrink.getDescription() + " | Цена: " + finalDrink.getCost() + " руб.\n");

        System.out.println("==== 3. CHAIN OF RESPONSIBILITY: Проверки бармена ====");
        BarCheckHandler barChecks = new AgeCheckHandler();
        barChecks
                .setNext(new SobrietyCheckHandler())
                .setNext(new WalletCheckerHandler());

        if (!barChecks.handle(guest, finalDrink.getCost())) {
            System.out.println("Бармен: «Извини, друг, сегодня без этого коктейля».\n");
            return;
        }
        System.out.println("Все проверки пройдены! Наливаем.\n");

        System.out.println("=== 4. STRATEGY: Оплата на барной стойке ===");
        BarCashier cashier = new BarCashier();
        cashier.setPaymentStrategy(new CashWithTipsStrategy(150));
        cashier.processPayment(finalDrink.getCost());
        System.out.println();

        System.out.println("==== 5 & 6. ADAPTER + PROXY: Передача заказа на приготовление ====");
        OldKitchenPrinter oldPrinter = new OldKitchenPrinter();
        BarOrderDispatcher adapter = new KitchenPrinterAdapter(oldPrinter);
        BarOrderDispatcher secureDispatcher = new BarDispatcherProxy(adapter,true);

        String ticketId = "BAR - 404";
        secureDispatcher.dispatchToBar(ticketId, finalDrink.getDescription());
        secureDispatcher.dispatchToBar(ticketId, finalDrink.getDescription());

    }
}

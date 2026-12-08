package org.example.decorator;

import org.example.model.Drinkable;

public class SmokePresentationDecortor extends DrinkDecorator {
    public SmokePresentationDecortor(Drinkable drink) {
        super(drink);
    }

    @Override
    public String getDescription() {
        return wrappedDrink.getDescription() + " + Подача с дымом";
    }

    @Override
    public double getCost() {
        return wrappedDrink.getCost() + 300;
    }
}

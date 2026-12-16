package org.example.decorator;

import org.example.model.Drinkable;

public class DoubleShotDecorator extends DrinkDecorator {
    public DoubleShotDecorator(Drinkable drink) {
        super(drink);
    }

    @Override
    public String getDescription() {
        return wrappedDrink.getDescription() + " + Двойной шот алкоголя";
    }

    @Override
    public double getCost() {
        return wrappedDrink.getCost() + 250;
    }
}

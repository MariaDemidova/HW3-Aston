package org.example.decorator;

import org.example.model.Drinkable;

abstract class  DrinkDecorator implements Drinkable {
    protected final Drinkable wrappedDrink;

    public DrinkDecorator(Drinkable drink) {
        if (drink == null) {
            throw new IllegalArgumentException("Оборачиваемый напиток не может быть null");
        }
        this.wrappedDrink = drink;
    }
}

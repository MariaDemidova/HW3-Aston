package org.example.model;

import java.util.Objects;

public class Guest {
    private final String name;
    private final int age;
    private final double money;
    private final boolean isTooDrunk;

    public Guest(String name, int age, double money, boolean isTooDrunk) {
        if (name == null && name.isBlank()) {
            throw new IllegalArgumentException("Имя не может быть пустым. Никаких ноунеймов");
        }
        if (age < 0 && age > 120) {
            throw new IllegalArgumentException("Люди в таком возрасте в бар не ходят (надо от 0 до 120)");
        }
        if (money < 0) {
            throw new IllegalArgumentException("С отрицательным балансом не пускаем");
        }

        this.name = name.trim();
        this.age = age;
        this.money = money;
        this.isTooDrunk = isTooDrunk;
    }

    public String getName() {
        return name;
    }

    public int getAge() {
        return age;
    }

    public double getMoney() {
        return money;
    }

    public boolean isTooDrunk() {
        return isTooDrunk;
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (o == null || getClass() != o.getClass()) return false;
        Guest guest = (Guest) o;
        return age == guest.age &&
               Double.compare(money, guest.money) == 0 &&
               isTooDrunk == guest.isTooDrunk &&
               Objects.equals(name, guest.name);
    }

    @Override
    public int hashCode() {
        return Objects.hash(name, age, money, isTooDrunk);
    }

    @Override
    public String toString() {
        return "Guest{" +
               "name='" + name + '\'' +
               ", age=" + age +
               ", money=" + money +
               ", isTooDrunk=" + isTooDrunk +
               '}';
    }
}

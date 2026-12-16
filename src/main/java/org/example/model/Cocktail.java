package org.example.model;

import java.util.ArrayList;
import java.util.List;
import java.util.Objects;

public class Cocktail implements Drinkable {
    private final String name;
    private final double basePrice;
    private final List<String> ingredients;
    private final String iceType;
    private final String garnish;

    public Cocktail(Builder builder) {
        this.name = builder.name;
        this.basePrice = builder.basePrice;
        this.ingredients = List.copyOf(builder.ingredients);
        this.iceType = builder.iceType;
        this.garnish = builder.garnish;
    }

    @Override
    public String getDescription() {
        return name + " [" + String.join(", ", ingredients) + ", лёд: " + iceType + ", украшение: " + garnish + "]";    }

    @Override
    public double getCost() {
        return basePrice;
    }

    public String getName() {
        return name;
    }

    public List<String> getIngredients() {
        return ingredients;
    }

    public String getIceType() {
        return iceType;
    }

    public String getGarnish() {
        return garnish;
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (o == null || getClass() != o.getClass()) return false;
        Cocktail cocktail = (Cocktail) o;
        return Double.compare(basePrice, cocktail.basePrice) == 0 &&
               Objects.equals(name, cocktail.name) &&
               Objects.equals(ingredients, cocktail.ingredients) &&
               Objects.equals(iceType, cocktail.iceType) &&
               Objects.equals(garnish, cocktail.garnish);
    }

    @Override
    public int hashCode() {
        return Objects.hash(name, basePrice, ingredients, iceType, garnish);
    }

    @Override
    public String toString() {
        return "Cocktail{" +
               "name='" + name + '\'' +
               ", basePrice=" + basePrice +
               ", ingredients=" + ingredients +
               ", iceType='" + iceType + '\'' +
               ", garnish='" + garnish + '\'' +
               '}';
    }


    public static class Builder {
        private String name;
        private double basePrice;
        private List<String> ingredients = new ArrayList<>();
        private String iceType = "Без льда";
        private String garnish = "Без украшений";

        public Builder(String name, double basePrice){
            if (name == null || name.isBlank()){
                throw new IllegalArgumentException("Название коктейля не может быть пустым");
            }
            if (basePrice < 0){
                throw new IllegalArgumentException("Цена коктейля не может быть меньше нуля");
            }
            this.name = name.trim();
            this.basePrice = basePrice;
        }

        public Builder addIngredient(String ingredient){
            if (ingredient == null || ingredient.isBlank()){
                throw new IllegalArgumentException("Ингридиент не может быть пустым");
            }
            this.ingredients.add(ingredient.trim());
            return this;
        }

        public Builder setIceType(String iceType){
            if (iceType == null || iceType.isBlank()){
                throw new IllegalArgumentException("Тип льда не может быть пустым");
            }
            this.iceType = iceType.trim();
            return this;
        }
        public Builder setGarnish(String garnish){
            if (garnish == null || garnish.isBlank()){
                throw new IllegalArgumentException("Украшение не может быть пустым");
            }
            this.garnish = garnish.trim();
            return this;
        }
        public Cocktail build() {
            if (ingredients.isEmpty()){
                throw new IllegalArgumentException("Нельзя приготовить без ингридиентов");
            }
            return new Cocktail(this);
        }
    }

}

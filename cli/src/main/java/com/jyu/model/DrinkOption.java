package com.jyu.model;

import java.util.List;
import java.util.Objects;

public class DrinkOption extends Product {
    final Recipe[] recipes;

    public DrinkOption(String name, int price, int making_time_ms, Recipe[] recipes) {
        super(name, price, making_time_ms);
        this.recipes = recipes;
    }

    @Override
    public String getRecipe() {
        return super.getRecipe() + "\n" +
                recipesToString();
    }

    public String recipesToString() {
        StringBuilder sb = new StringBuilder();
        int i = 1;
        for (Recipe recipe : recipes) {
            sb.append(i++).append(". ").append(recipe.getName()).append(" ").append(recipe.getCapacity()).append("\n");
        }
        return sb.toString();
    }

    @Override
    public int make(List<Recipe> recipes) throws InterruptedException {
        if (validateRecipes(recipes)) {
            super.make(recipes);
            return price;
        }
        return 0;
    }

    private boolean validateRecipes(List<Recipe> recipes) {
        if (this.recipes.length != recipes.size())
            return false;

        for (int i = 0; i < recipes.size(); i++) {
            if (!Objects.equals(this.recipes[i].getName(), recipes.get(i).getName()))
                return false;
            if (!Objects.equals(this.recipes[i].getCapacity(), recipes.get(i).getCapacity()))
                return false;
        }

        return true;
    }
}

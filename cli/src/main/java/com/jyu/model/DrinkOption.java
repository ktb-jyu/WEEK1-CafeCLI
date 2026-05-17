package com.jyu.model;

public class DrinkOption extends Product{
    private final Recipe[] recipes;

    public DrinkOption(String name, int price, int making_time_ms, Recipe[] recipes){
        super(name, price, making_time_ms);
        this.recipes = recipes;
    }

    @Override
    public String getRecipe(){
        StringBuilder sb = new StringBuilder(super.getRecipe());

        int i = 1;
        for(Recipe recipe : recipes){
            sb.append("\n").append(i).append(". ")
                    .append(recipe.getName()).append(" ").append(recipe.getCapacity())
                    .append("\n");
        }

        return sb.toString();
    }
}

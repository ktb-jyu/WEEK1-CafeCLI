package com.jyu.model;

public class Drink extends Product{
    private final char size;
    private final boolean icy;
    private final Recipe[] recipes;

    public Drink(String name, int price, int making_time_ms, char size, boolean icy, Recipe[] recipes){
        super(name, price, making_time_ms);
        this.size = size;
        this.icy = icy;
        this.recipes = recipes;
    }

    @Override
    public String getRecipe(){
        StringBuilder sb = new StringBuilder();
        sb.append("\uD83D\uDCCC ")
                .append(name).append("(").append(size).append(")").append(icy ? "(ICE)" : "(HOT)").append("\n")
                .append("가격: ").append(price).append(", ")
                .append("소요 시간: ").append(making_time_ms).append("\n");

        int n = 1;
        for(Recipe recipe : recipes){
            sb.append(n++).append(". ").append(recipe.getName()).append(" ").append(recipe.getCapacity()).append("\n");
        }
        return sb.toString();
    }
}

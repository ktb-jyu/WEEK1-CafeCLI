package com.jyu.model;

public class Drink extends DrinkOption{
    private final char size;
    private final boolean icy;

    public Drink(String name, int price, int making_time_ms, char size, boolean icy, Recipe[] recipes){
        super(name, price, making_time_ms, recipes);
        this.size = size;
        this.icy = icy;
    }

    public String getName(){
        return name+"("+size+")"+(icy ? "(ICE)" : "(HOT)");
    }

    @Override
    public String getRecipe(){
        return "\uD83D\uDCCC " +
                name + "(" + size + ")" + (icy ? "(ICE)" : "(HOT)") + "\n" +
                "가격: " + price + ", " +
                "소요 시간: " + making_time_ms + "\n" +
                recipesToString();
    }
}

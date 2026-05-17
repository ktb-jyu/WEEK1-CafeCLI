package com.jyu.model;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public class Cafe {
    private int reserve;
    private int profit;
    private final List<Drink> drinks;
    private final List<DrinkOption> drink_options;
    private final Map<Integer, String> orders = new HashMap<>();
    private boolean open;
    private final Map<String, Base> drink_bases = new HashMap<>();
    private final Map<String, Ingredient> drink_ingredients = new HashMap<>();

    public Cafe() {
        drinks = new ArrayList<>();
        drink_options = new ArrayList<>();
    }

    public List<Drink> getDrinks() {
        return drinks;
    }

    public List<DrinkOption> getDrink_options() {
        return drink_options;
    }

    public void addDrink(Drink drink) {
        drinks.add(drink);
    }

    public void addDrink_option(DrinkOption option) {
        drink_options.add(option);
    }

    public void sell(int price){
        profit += price;
    }

    public int getProfit(){
        return profit;
    }
}

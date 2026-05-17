package com.jyu.model;

import java.util.*;

public class Cafe {
    private int profit;
    private final List<Drink> drinks;
    private final List<DrinkOption> drinkOptions;
    private final Queue<Order> orders;

    public Cafe() {
        drinks = new ArrayList<>();
        drinkOptions = new ArrayList<>();
        orders = new ArrayDeque<>();
    }

    public List<Drink> getDrinks() {
        return drinks;
    }

    public List<DrinkOption> getDrinkOptions() {
        return drinkOptions;
    }

    public void addDrink(Drink drink) {
        drinks.add(drink);
    }

    public void addDrinkOption(DrinkOption option) {
        drinkOptions.add(option);
    }

    public void sell(int price) {
        profit += price;
    }

    public int getProfit() {
        return profit;
    }

    public void addOrder(Order order) {
        orders.offer(order);
    }

    public Order getOrder(){
        return orders.poll();
    }
}

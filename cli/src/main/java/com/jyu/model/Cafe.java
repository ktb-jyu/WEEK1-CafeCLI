package com.jyu.model;

import java.util.*;

public class Cafe {
    private int reserve;
    private int profit;
    private final List<Drink> drinks;
    private final List<DrinkOption> drink_options;
    private final Queue<Order> orders;
    private boolean open;
    private final Map<String, Base> drink_bases = new HashMap<>();
    private final Map<String, Ingredient> drink_ingredients = new HashMap<>();

    public Cafe() {
        drinks = new ArrayList<>();
        drink_options = new ArrayList<>();
        orders = new ArrayDeque<>();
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

    public void sell(int price) {
        profit += price;
    }

    public int getProfit() {
        return profit;
    }

    public void addOrder(Order order) {
        orders.offer(order);
        // #region agent log
        try (var w = new java.io.FileWriter("debug-699fb1.log", true)) {
            w.write(String.format("{\"sessionId\":\"699fb1\",\"hypothesisId\":\"C\",\"location\":\"Cafe.addOrder\",\"message\":\"order enqueued\",\"data\":{\"orderNumber\":%d,\"queueSize\":%d,\"orderNull\":%b},\"timestamp\":%d}%n",
                    order != null ? order.getNumber() : -1, orders.size(), order == null, System.currentTimeMillis()));
        } catch (Exception ignored) {}
        // #endregion
    }

    public Order getOrder(){
        Order polled = orders.poll();
        // #region agent log
        try (var w = new java.io.FileWriter("debug-699fb1.log", true)) {
            w.write(String.format("{\"sessionId\":\"699fb1\",\"hypothesisId\":\"A\",\"location\":\"Cafe.getOrder\",\"message\":\"order polled\",\"data\":{\"polledNumber\":%d,\"queueSizeAfter\":%d,\"polledNull\":%b},\"timestamp\":%d}%n",
                    polled != null ? polled.getNumber() : -1, orders.size(), polled == null, System.currentTimeMillis()));
        } catch (Exception ignored) {}
        // #endregion
        return polled;
    }

    public int getPendingOrderCount() {
        return orders.size();
    }
}

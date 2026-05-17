package com.jyu.model;

import java.util.ArrayList;
import java.util.List;

public class OrderContent {
    private final Product mainProduct;
    private final List<DrinkOption> drinkOptions;

    public OrderContent(Product product) {
        this.mainProduct = product;
        drinkOptions = new ArrayList<>();
    }

    public Product getMainProduct() {
        return mainProduct;
    }

    public void addDrinkOption(DrinkOption option) {
        drinkOptions.add(option);
    }

    public List<DrinkOption> getDrinkOptions() {
        return drinkOptions;
    }
}

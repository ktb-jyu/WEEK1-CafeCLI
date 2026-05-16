package com.jyu.model;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public class Cafe {
    private int reserve;
    private int sales;
    private Map<String, List<Product>> menu;
    private final Map<Integer, String> orders = new HashMap<>();
    private boolean open;
    private final Map<String, Base> drink_bases = new HashMap<>();
    private final Map<String, Ingredient> drink_ingredients = new HashMap<>();

    public Cafe(){
        menu = new HashMap<>();
    }

    public Map<String, List<Product>> getMenu(){
        return menu;
    }

    public void setMenu(String name, Product product){
        List<Product> products = menu.getOrDefault(name, new ArrayList<>());
        products.add(product);
        menu.put(name, products);
    }
}

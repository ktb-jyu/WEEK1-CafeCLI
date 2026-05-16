package com.jyu.model;

public class Recipe {
    private final String name;
    private final int capacity;

    public Recipe(String name, int capacity){
        this.name = name;
        this.capacity = capacity;
    }

    public String getName(){
        return name;
    }

    public int getCapacity(){
        return capacity;
    }
}

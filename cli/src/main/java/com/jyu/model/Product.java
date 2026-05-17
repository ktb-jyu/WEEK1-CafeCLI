package com.jyu.model;

import java.util.List;

import static java.lang.Thread.sleep;

public class Product {
    String name;
    int price;
    int making_time_ms;

    public Product(String name, int price, int making_time_ms){
        this.name = name;
        this.price = price;
        this.making_time_ms = making_time_ms;
    }

    public String getRecipe(){
        return "\uD83D\uDCCC " + name + "\n가격: " + price + ", " + "소요 시간: " + making_time_ms;
    }

    public String getName(){
        return name;
    }

    public int make(List<Recipe> recipes) throws InterruptedException {
        System.out.printf("%s 제조 중...\n", name);
        sleep(making_time_ms);
        return price;
    }
}

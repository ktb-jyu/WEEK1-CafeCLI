package com.jyu.model;

public class Product {
    int price;
    int making_time_ms;

    public Product(int price, int making_time_ms){
        this.price = price;
        this.making_time_ms = making_time_ms;
    }

    public String getRecipe(){
        return "\n가격: " + price + ", " + "소요 시간: " + making_time_ms;
    }
}

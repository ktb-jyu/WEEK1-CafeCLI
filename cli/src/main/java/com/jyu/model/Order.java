package com.jyu.model;

import java.util.ArrayList;
import java.util.List;

public class Order {
    private final int number;
    private final List<OrderContent> contents;

    public Order(int number) {
        this.number = number;
        contents = new ArrayList<>();
    }

    public int getNumber() {
        return number;
    }

    public void addContent(OrderContent content) {
        contents.add(content);
    }

    public int getContentsCount() {
        return contents.size();
    }

    public OrderContent getContent(int i) {
        return contents.get(i);
    }
}

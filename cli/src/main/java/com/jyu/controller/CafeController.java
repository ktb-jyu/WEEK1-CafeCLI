package com.jyu.controller;

import com.jyu.model.Cafe;
import com.jyu.model.Drink;
import com.jyu.model.Product;
import com.jyu.model.Recipe;

import java.util.List;
import java.util.Map;
import java.util.Scanner;

public class CafeController {
    private final Scanner scanner = new Scanner(System.in);
    private final Cafe cafe = new Cafe();

    public void run() {

        // 테스트용 데이터 추가
        Product p1 = new Product(1000, 200);
        Recipe[] p2_recipes = new Recipe[2];
        p2_recipes[0] = new Recipe("water", 120);
        p2_recipes[1] = new Recipe("espresso", 50);
        Product p2 = new Drink(4700, 1000, 'G', true, p2_recipes);

        cafe.setMenu("샷추가", p1);
        cafe.setMenu("아메리카노", p2);
        //

        while (true) {
            printMainCommandList();
            String choice = scanner.nextLine().trim();

            switch (choice) {
                case "1":
                    break;
                case "2":
                    System.out.println("등록된 모든 메뉴와 레시피를 조회합니다.\n");
                    printMenuWithRecipe(cafe.getMenu());
                    break;
                case "3":
                    System.out.println("영업을 종료합니다.");
                    return;
                default:
                    System.out.println("잘못된 입력입니다. 목록에 포함된 번호 중 한 개를 입력하세요.\n ex) 1\n");
            }
        }
    }

    private void printMainCommandList() {
        System.out.println("===============================");
        System.out.println("Welcome to Janna's Dream Cafe!");
        System.out.println("===============================");
        System.out.println("아래 동작 중 한 개의 번호를 입력하세요.");
        System.out.println("1. 영업 시작");
        System.out.println("2. 레시피 조회");
        System.out.println("3. 영업 종료(Exit)");
        System.out.print("\uD83D\uDC49 ");
    }

    private void printMenuWithRecipe(Map<String, List<Product>> menu) {
        menu.forEach((name, products) -> {
            products.forEach(product -> {
                System.out.print(name);
                System.out.println(product.getRecipe());
            });
        });
    }
}

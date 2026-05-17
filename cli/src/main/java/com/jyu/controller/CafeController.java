package com.jyu.controller;

import com.jyu.model.*;

import java.util.List;
import java.util.Scanner;

public class CafeController {
    private final Scanner scanner = new Scanner(System.in);
    private final Cafe cafe = new Cafe();

    public void run() {

        // 테스트용 데이터 추가
        Recipe[] p1_recipes = new Recipe[1];
        p1_recipes[0] = new Recipe("espresso", 20);
        DrinkOption p1 = new DrinkOption("샷추가", 1000, 200, p1_recipes);

        Recipe[] p2_recipes = new Recipe[2];
        p2_recipes[0] = new Recipe("water", 120);
        p2_recipes[1] = new Recipe("espresso", 40);
        Drink p2 = new Drink("아메리카노", 4700, 1000, 'G', true, p2_recipes);

        cafe.addDrink_option(p1);
        cafe.addDrink(p2);
        //

        while (true) {
            printMainCommandList();
            String choice = scanner.nextLine().trim();

            switch (choice) {
                case "1":
                    System.out.println("\n영업을 시작합니다.");
                    startBusiness();
                    break;
                case "2":
                    System.out.println("\n등록된 모든 메뉴와 레시피를 조회합니다.\n");
                    printMenuWithRecipe(cafe.getDrinks(), cafe.getDrink_options());
                    break;
                case "3":
                    System.out.println("\n영업을 종료합니다.");
                    return;
                default:
                    System.out.println("\n잘못된 입력입니다. 목록에 포함된 번호 중 한 개를 입력하세요.\n ex) 1\n");
            }
        }
    }

    private void printMainCommandList() {
        System.out.println("===============================");
        System.out.println("\uD83D\uDE3AWelcome to Janna's Dream Cafe!\uD83D\uDE38");
        System.out.println("===============================");
        System.out.println("아래 동작 중 한 개의 번호를 입력하세요.");
        System.out.println("1. 영업 시작");
        System.out.println("2. 레시피 조회");
        System.out.println("3. 영업 종료(Exit)");
        System.out.print("\uD83D\uDC49 ");
    }

    private void printMenuWithRecipe(List<Drink> drink, List<DrinkOption> drink_options) {
        drink.forEach((product) -> {
            System.out.println(product.getRecipe());
        });
        drink_options.forEach(option -> {
            System.out.println(option.getRecipe());
        });
    }

    private void startBusiness() {
        for (int i = 0; i < 3; i++) {
            System.out.println("\uD83D\uDD14 새로운 주문");

        }
    }
}

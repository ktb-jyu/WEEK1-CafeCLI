package com.jyu.controller;

import com.jyu.model.*;

import java.util.*;

public class CafeController {
    private final Scanner scanner;
    private final Cafe cafe;
    private final Random random;

    public CafeController() {
        scanner = new Scanner(System.in);
        cafe = new Cafe();
        random = new Random();
    }

    public void run() {

        // 테스트용 데이터 추가
        Recipe[] p1_recipes = new Recipe[1];
        p1_recipes[0] = new Recipe("espresso", 20);
        DrinkOption p1 = new DrinkOption("샷추가", 1000, 200, p1_recipes);
        Recipe[] p11_recipes = new Recipe[2];
        p11_recipes[0] = new Recipe("espresso", 20);
        p11_recipes[1] = new Recipe("espresso", 20);
        DrinkOption p11 = new DrinkOption("더블샷추가", 2000, 400, p11_recipes);

        Recipe[] p2_recipes = new Recipe[3];
        p2_recipes[0] = new Recipe("water", 120);
        p2_recipes[1] = new Recipe("espresso", 40);
        p2_recipes[2] = new Recipe("ice", 100);
        Drink p2 = new Drink("아메리카노", 4700, 1000, 'G', true, p2_recipes);
        Recipe[] p22_recipes = new Recipe[2];
        p22_recipes[0] = new Recipe("milk", 180);
        p22_recipes[1] = new Recipe("espresso", 40);
        Drink p22 = new Drink("카페라떼", 5500, 1000, 'G', false, p22_recipes);

        cafe.addDrink_option(p1);
        cafe.addDrink_option(p11);
        cafe.addDrink(p2);
        cafe.addDrink(p22);
        //

        while (true) {
            printMainCommandList();
            String choice = scanner.nextLine().trim();

            switch (choice) {
                case "1":
                    System.out.println("\n영업을 시작합니다.");
                    proceedBusiness();
                    System.out.println("🌆 영업을 종료합니다.");
                    System.out.printf("\uD83D\uDCD1 총 수익은 %d원입니다.\n", cafe.getProfit());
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
        System.out.println("\uD83C\uDF79 음료");
        drink.forEach((product) -> {
            System.out.println(product.getRecipe());
        });

        System.out.println("\uD83C\uDF80 음료 추가 메뉴");
        drink_options.forEach(option -> {
            System.out.println(option.getRecipe());
        });
    }

    private void proceedBusiness() {
        List<Drink> menuDrinks = cafe.getDrinks();
        List<DrinkOption> menuDrinkOptions = cafe.getDrink_options();

        for (int i = 1; i <= 3; i++) {
            Order order = makeOrder(i, menuDrinks, menuDrinkOptions);
            cafe.addOrder(order);
        }

        Order order = cafe.getOrder();
        int profit;

        while (order != null) {
            System.out.printf("\uD83D\uDD14 %d번 주문\n", order.getNumber());
            int contentsCount = order.getContentsCount();
            for (int i = 0; i < contentsCount; i++) {
                OrderContent content = order.getContent(i);

                profit = processOrder(content.getMainProduct());
                if (profit == -1) return;

                List<DrinkOption> options = content.getDrinkOptions();
                for (DrinkOption option : options) {
                    int subProfit = processOrder(option);

                    if (subProfit == -1) return;
                    if (subProfit == 0) profit = 0;
                    else profit += subProfit;
                }

                calculateProfit(profit);
            }
            order = cafe.getOrder();
        }
    }

    private int processOrder(Product order) {
        System.out.printf("\uD83D\uDCCB %s\n", order.getName());

        try {
            List<Recipe> inputRecipes = getInputRecipes();
            return order.make(inputRecipes);
        } catch (InterruptedException e) {
            Thread.currentThread().interrupt();
            System.out.println("내부 문제 발생으로 영업을 강제 종료합니다.");
            return -1;
        }
    }

    private Order makeOrder(int number, List<Drink> drinks, List<DrinkOption> drinkOptions) {
        Order order = new Order(number);

        int contentCount = random.nextInt(3) + 1;
        for (int i = 0; i < contentCount; i++) {
            OrderContent content = makeOrderContent(drinks, drinkOptions);
            order.addContent(content);
        }

        return order;
    }

    private OrderContent makeOrderContent(List<Drink> drinks, List<DrinkOption> drinkOptions) {
        Product mainProduct = drinks.get(random.nextInt(drinks.size()));
        OrderContent orderContent = new OrderContent(mainProduct);

        if (random.nextInt(100) < 30) {
            DrinkOption drinkOption = drinkOptions.get(random.nextInt(drinkOptions.size()));
            orderContent.addDrinkOption(drinkOption);
        }

        return orderContent;
    }

    private List<Recipe> getInputRecipes() {
        List<Recipe> recipes = new ArrayList<>();
        StringTokenizer st;
        String input;

        while (true) {
            input = scanner.nextLine().trim();
            if ("end".equals(input)) break;

            st = new StringTokenizer(input);
            if (st.countTokens() != 2) {
                System.out.println("재료 이름과 용량을 입력해주세요.\nex) 얼음 10");
                continue;
            }

            String name = st.nextToken();
            int capacity = Integer.parseInt(st.nextToken());
            Recipe recipe = new Recipe(name, capacity);
            recipes.add(recipe);
        }
        return recipes;
    }

    private void calculateProfit(int profit) {
        if (0 < profit) {
            cafe.sell(profit);
            System.out.printf("\uD83D\uDCB0 +%d\n", profit);
        } else {
            System.out.println("레시피가 일치하지 않아 손님께 사죄의 배상금을 지불합니다.");
            cafe.sell(-333);
            System.out.printf("\uD83D\uDCB8 -%d\n", 333);
        }
    }

}

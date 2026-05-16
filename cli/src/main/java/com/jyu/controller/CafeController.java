package com.jyu.controller;

import java.util.Scanner;

public class CafeController {
    private final Scanner scanner = new Scanner(System.in);

    public void run(){
        while(true) {
            printMainCommandList();
            String choice = scanner.nextLine().trim();

            switch (choice) {
                case "1":
                    break;
                case "2":
                    break;
                case "3":
                    System.out.println("영업을 종료합니다.");
                    return;
                default:
                    System.out.println("잘못된 입력입니다. 목록에 포함된 번호 중 한 개를 입력하세요.\n ex) 1\n");
            }
        }
    }

    private void printMainCommandList(){
        System.out.println("===============================");
        System.out.println("Welcome to Janna's Dream Cafe!");
        System.out.println("===============================");
        System.out.println("아래 동작 중 한 개의 번호를 입력하세요.");
        System.out.println("1. 영업 시작");
        System.out.println("2. 레시피 조회");
        System.out.println("3. 영업 종료(Exit)");
        System.out.print("\uD83D\uDC49 ");
    }
}

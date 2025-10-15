package com.korit.study.ch04;

import java.util.Scanner;

public class Controller02 {

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("name:");
        String name = sc.nextLine();
        switch (name)
        {
            case "송민아":
                System.out.println("1");
                break;
            case "송민":
                System.out.println("2");
                break;
            case "이":
                System.out.println("3");
                break;
            default:
                System.out.println("나머지");
        }


    }
}

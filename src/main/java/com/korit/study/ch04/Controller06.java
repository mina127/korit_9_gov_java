package com.korit.study.ch04;
import java.util.Scanner;
public class Controller06 {
    public static void main(String[] args) {
//        for (int i = 0; i < 5; i++){
//            System.out.println("i = " + i);
//            for(int j = 0; i < i; j++ ){
//                System.out.println("j =" + j);
//            }
//        }

        Scanner scanner = new Scanner(System.in);
        int a = scanner.nextInt();
        int b = scanner.nextInt();

        int c = b - a + 1;

        for (int i = 0; i <= c; i++){
            int dan = (b - i);
            System.out.println(i + "단");

            for(int j = 0; j < 9; j++ ){
                int n = 9 - j;
                System.out.println(String.format("%d x %d = %d",dan,n,dan * n));
            }
        }
    }
}

package com.korit.study.ch05;

public class Star1 {
    public static void main(String[] args) {
        int n = 6;
        for (int i = 0 ; i < n; i++){
            for (int j = 0; j  < n - i ; j ++){
                System.out.print(" ");
            }
            for (int j = 0; j < i + 1 ; j ++){

                System.out.print("*");
            }
            for (int j = 0; j < i + 1 ; j ++){

                System.out.print("*");
            }

            System.out.println();

        }
        for (int i = 0 ; i < n; i++){
            for (int j = 0; j < i + 1 ; j ++){

                System.out.print(" ");
            }
            for (int j = 0; j  < n - i ; j ++){
                System.out.print("*");
            }
            for (int j = 0; j  < n - i ; j ++){
                System.out.print("*");
            }



            System.out.println();

        }
        for (int i = 0; i < n; i++){
            System.out.println(i < (n / 2) ? (i * 2) * 1 : ((n - i - 1) * 2) + 1);
        }
        for (int i = 0 ; i < n; i++){
            System.out.println(i < (n / 2) ? (n / 2) - i : i - (n / 2));
        }
        System.out.println();
        System.out.println();

        for (int i = 0; i < 10; i++){
            System.out.println(10 - i);
        }
    }
}

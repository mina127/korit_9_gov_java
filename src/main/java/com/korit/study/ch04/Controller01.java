package com.korit.study.ch04;

public class Controller01 {
    private static void main(String[] args) {
        int n = 10;
        String text = n > 5 ? "5보다 큽니다." : "5이하 입니다.";
        System.out.println(text);
        if (n > 5){
            System.out.println("5보다 큽니다.");
        }
//        if (n <= 5){
//            System.out.println("5이하 입니다.");
//        }이렇게 하지말고 else 사용
        else{
            System.out.println("5이하 입니다.");
        }
        int score = 85;
        if (score >= 95){
            System.out.println("A+");
        }
        else if(score >= 90){
                System.out.println("A");
            } else if(score >= 85){
                    System.out.println("B+");
                }
                else {
                    System.out.println("B");
                }
            }



}

package com.korit.study.ch06;


import java.util.Date;

public class nn {
    public static void main(String[] args) {
        hello();

    }
    public static void hello() {// No.1 - 1
        // 여기에 코드 작성
        System.out.println("안녕하세요!");
    }
    public static void hh(String name) { //No.1 - 2
        // 여기에 코드 작성
        System.out.println("안녕하세요! [" + name +"] 님!");
    }
    public static int sq(int number) {// No.1 - 3
        // 여기에 코드 작성
        return number * number;
    }
    public static String str(int d, int m) {// No. 1 -4
        // 여기에 코드 작성
        Date now = new Date();
        int h = now.getHours();
        int n = now.getMinutes();



        return d == h && m == n ?"현재 시간입니다." : "현재시간 아님";
    }




}

package com.korit.study.ch03;

import java.io.InputStream;
import java.util.Scanner;

public class input01 {
    public static void main(String[] args) {

        InputStream inputStream = System.in;
        Scanner s = new Scanner(inputStream);
        String str = s.nextLine();

        System.out.println(String.format("입력값: %s",str));
        String a = s.nextLine();
        System.out.println(String.format("주소: %s",a ));




    }
}

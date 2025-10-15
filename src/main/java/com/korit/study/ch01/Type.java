package com.korit.study.ch01;

import java.time.LocalDateTime;
import java.util.Date;

/**
 *
 */
public class Type {
    public static void main(String[] args) {
        /**
         * 논리 자료형
         */
        boolean open = true;

        System.out.println(open);

        open = false;

        System.out.println(open);
//        문자 자료형
        char lastName = '송';
//      문자 하나만 할당가능 문자열 xx
        System.out.println(lastName);
//        문자열 자료형
        String firstName = "민아";
        System.out.println(firstName);
        String contents1 = "안녕하세요. \n송민아 입니다.";
        System.out.println(contents1);

        String contents2 = """
                안녕하세요.
                송민아 입니다.
                """;


//        숫자
        System.out.println(contents2);
        double avg = 89.33;
        System.out.println(avg);
        int number = 10000000;
        System.out.println(number);
        int nowTime = (int) new Date().getTime();// 명시적 형변환
        System.out.println(nowTime);
        long longNumber = 2222000000L;
        System.out.println(longNumber);

//        상수(대문자로 쓰자는 약속)
        final String uploadPath = "~/upload/image";// 값이 바뀌면 안되는것 앞에  final 붙이기
        final String UPLOAD_PATH = "~/upload/image"; // 맞는 표기법

    }
}

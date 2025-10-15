package com.korit.study.ch01;

public class Operator {
    public static void main(String[] args) {
//        산술연산
        int n1 = 10;
        int n2 = 5;
        int r1 = n1 + n2;
        System.out.println(r1);

//        문자열 더하기
        String text1 = "문자열";
        String text2 = "합치기";
        String text3 = text1 + text2;
        System.out.println(text3);
        System.out.println("문자열2" + " " +"합치기2"+text1+": "+text2);

//        연산으로 인한 캐스팅
        double n3 = 2.1;
        int n4 = 10;
        System.out.println(n3 + n4);
        //다른 타입끼리 더했을때 상위의 자료형으로 업캐스팅 후 진행됨.

        String n5 = "" + 2.1;
//        더해지는 순간 문자열
        double n6 = 10.12;
        double n7 = Double.parseDouble(n5)+n6;
        System.out.println(n7);

        System.out.println(10 + 'a');
        System.out.println((char)('a' + 10));
        System.out.println('a' + 'b');// + 연산은 문자열이 아니고 문자여서 수학적 연산발생
        //그래서 결과가  97+98 로 계산됨.

        System.out.println("" + 'a' + 'b');//ab
        System.out.println('a' + 'b' + "");//195 <- 문자열인 195로 출력됨
//      계산은 순서가 중요함 (우선순위)


        int n8 = 10;
        int n9 = 2;
        int n10 = n8 % n9;
        System.out.println(n10);

    }
}

package com.korit.study.ch02;

public class Operator05 {
    public static void main(String[] args) {

//        삼항연산자

        boolean a = 10 > 0;
        String r1 = 10 > 0 ? "영보다 커" : "영보다 작아";
        double r2 = 10 > 0 ? 1.1 : 2.2;
        char r3 = 10 > 0 ? 'o' : 'x';
//         자료형 통일 시켜줘야함
        String r4 = -10 > 0 ? "영보다 커" :(-10 > -20 ? "마이너스 이십보다 커" : "작아");
        String r5 = 2002 % 100 == 0 ? "100의 배수" : "100의 배수가 아님";


//        문제 3


        int year =2000; //2024년
        //윤년인지 확인
        //윤년 4의 배수 && 100의 배수가 아니거나
        //또는 400의 배수이면 윤년

        String r = (year % 4 == 0 && year % 100 !=0) || year % 400 == 0 ? "윤년입니다":"평년입니다.";
        System.out.println(r);


//        문제 4
        int 현재잔액 = 150000;
        int 출금금액 = 120000;
        boolean 출금불가능 = 현재잔액 - (출금금액 + 1000) < 0;
        int 출금액 = 출금불가능 ? 0 :출금금액 +1000; // 수수료 1000원 포함해서

        //String status = 현재잔액 >= 출금금액 + 1000 ? "성공" : "실패";
        String status = 현재잔액 - (출금금액 + 1000) < 0 ? "실패" : "성공";
        int 거래후잔액 = 출금불가능 ? 현재잔액 : 현재잔액 -(출금금액 + 1000);// 수수료 제외
        System.out.println("거래 상태: "+ status);
        System.out.println("출금액: "+ 출금액+" 원 (수수료 1000원 포함)");






//
    }
}

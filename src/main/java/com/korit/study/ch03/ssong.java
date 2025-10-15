package com.korit.study.ch03;

import java.util.Scanner;

public class ssong {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        String id = "";
        String code = "";
        String p = "";
        int a = 0;
        int b = 0;
        int num = 0;
        String address = "";
        int dan = 0;

        System.out.print("고객 ID를 입력하세요:");
        id = scanner.next();
        System.out.print("상품 코드를 입력하세요:");
        code = scanner.next();


        scanner.nextLine();
        System.out.print("상품명을 입력하세요:");
        p = scanner.nextLine();
        System.out.print("수량를 입력하세요:");
        a = scanner.nextInt();
        System.out.print("단가를 입력하세요:");
        b = scanner.nextInt();
        System.out.print("우편번호를 입력하세요:");
        num = scanner.nextInt();
        scanner.nextLine();
        System.out.print("배송 주소를 입력하세요:");
        address = scanner.nextLine();
        dan = b * a;
        String fee = dan >= 30000 ? "무료" : "";
        System.out.println("=== 주문 확인서 ===");
        System.out.println("고객 ID:" + id);
        System.out.println("상품 정보:");
        System.out.println("\t- 상품코드:" + code);
        System.out.println("\t- 상품명:" + p);
        System.out.println(String.format("\t- 단가: %,d원 x %d개 = %,d원",b,a,dan));
        System.out.println("배송정보:");
        System.out.println("\t- 우편번호:" + num);
        System.out.println("\t- 주소:" + address);
        System.out.println("\t- 배송비:" + fee + "(3만원 이상 구매)");
        System.out.println(String.format("총 결제 금액 : %,d원",dan));






    }
}

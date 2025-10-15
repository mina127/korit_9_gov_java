package com.korit.study.ch04;

import java.util.Scanner;

public class Controller03 {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);


        boolean isOpen = true;

        while(isOpen){
            System.out.print("문을 열고 들어왔습니다.");
            System.out.print("문을 닫으시겠습니까? (y/n)");
            String cmd = scanner.nextLine();
            isOpen = ! "y".equals(cmd); // 문자열 y가 같니?
        }
        System.out.println("문을 닫고 나왔습니다.");
        while(true){
            System.out.print("문을 열고 들어왔습니다.");
            System.out.print("문을 닫으시겠습니까? (y/n)");
            String cmd = scanner.nextLine();
            if("y".equals(cmd)){
                break; // 위에랑 동일한 구문
            }


        }
        while(true){
            System.out.print("안쪽 반복 y/n");
            String cmd =scanner.nextLine();
            if("y".equals(cmd)){
                while (true){
                    System.out.print("두번째 반복 y/n");
                    String cmd2 = scanner.nextLine();
                    if("n".equals(cmd2)){
                        break;
                    }
                }
            } else{
                System.out.println("종료");
                break;
            }
//            폴더구조 (뒤로가기처럼)

        }

    }
}

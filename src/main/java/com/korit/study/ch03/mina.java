package com.korit.study.ch03;
import java.util.Scanner;
public class mina {
    public static void main(String[] args) {
        Scanner scanner =  new Scanner(System.in);
        System.out.print("학생이름: ");
        String name = scanner.nextLine();

        System.out.print("학생나이: ");
        int age = scanner.nextInt();
        System.out.print("학생학년: ");
        int grade = scanner.nextInt();

        System.out.print("국어: ");
        int k = scanner.nextInt();

        System.out.print("영어: ");
        int e = scanner.nextInt();
        System.out.print("수학: ");
        int m = scanner.nextInt();
        scanner.nextLine();
        System.out.print("자기소개: ");
        String pr = scanner.nextLine();
        System.out.println("=== 학생 정보 ===");
        System.out.println("이름:"+name);
        System.out.println(String.format("%d세 (고등학교 %d학년)",age,grade));
        double avg = (k+m+e)/3.0;
        String aaa = avg >= 90 ? "A" : avg >=80 ?  "B" : avg < 80 ? "F" : "";
        System.out.println("성적:\n"+
                            "국어:" + k + "점\n" +
                           "영어:" + e + "점\n" +
                           "수학:" + m + "점\n" +
                    "평균:"+avg+"점" + "(학점:" + aaa +")"
        );

        System.out.println(String.format("""
                이름 %s
                나이 %d
                성적:
                    국어:
                
                
                
                """));
        System.out.println("자기소개:"+pr);



    }
}

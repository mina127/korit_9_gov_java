package com.korit.study.ch09;

import java.util.Scanner;

class Student{
    String name;
    int age;
    boolean bb;
}
public class StudentMain {
    //2명의 학생정보를 객체를 사용하여 정의하고 출력하는 프로그램을 작성하시오.
    /*
    이름: 송민아
    나이 : 23
    성별 : 남 (true),여 (false)
     */
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        Student st = new Student();
        st.name = sc.nextLine();
        st.age = sc.nextInt();
        st.bb = sc.nextBoolean();
        System.out.println(String.format("%s, %d",st.name,st.age));
        if(st.bb){
            System.out.println("남자");
        }else
            System.out.println("여자");


    }




}

package com.korit.study.ch05;

public class Array01 {
    public static void main(String[] args) {
        int n1 = 1;
        int n2 = 2;
        int n3 = 3;
        int [] n  = {1, 2, 3};
        int[] nu2 = new int[] {1, 2, 3};// 크기를 5만큼 할당하고 1,2,3 외에 0을 넣고 싶으면 1,2,3,0,0 해야함.
        int [] nu3 =new int[3]; // 강추

        System.out.println(new int[] {1,2,3}[0]);// 1,2,3 배열에서 0번 인덱스 출력 -> 1
        // new int[] 생략불가 배열인걸 명시해줘야 하기 때문


        for (int i = 0; i < 3; i++){
            System.out.println(nu3[i]);
        }
        String [] names =  {"송민아","송","민아"};
        for (int i = 0; i < 3; i++){
            System.out.println("name:"+names[i]);
        }


    }
}

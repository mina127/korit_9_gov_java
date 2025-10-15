package com.korit.study.ch07;

import java.util.Scanner;

public class ArrayListFunction02_1 {
    public static int[] InputNum(int[] a){
        Scanner sc = new Scanner(System.in);
        System.out.print("(1~45까지 중복없이 입력하시오)>>");
        for(int i = 0; i < 6; i++){
            a[i] = sc.nextInt();


        }
        return a;

    }
    public static int[] Com(int [] ran){
        for(int i = 0 ; i < 6; i++){

            ran[i] = (int) (Math.random()*45)+1;
            for(int j = 0 ; j < i; j++){
                if(ran[i]==ran[j]){
                    i--;
                    break;}
            }

        }
        return ran;


    }
    public static void ppp(int [] s){
        for(int i = 0; i < 6; i++){
            System.out.print(s[i]+ " ");
        }

    }
    public static void printArr(int[] arr){
        for(int i = 0; i < 6; i++){//내가 넣은 숫자 출력
            System.out.print(arr[i] + " ");

        }
        System.out.println();

    }
    public static void XO(int[] arr,int[] ran){
        int c = 0;
        for(int i = 0 ; i < 6; i++){
            for(int j = 0 ; j < 6; j++){
                if(ran[i] == arr[j]){
                    //System.out.println(arr[i] + " o");
                    c++;

                }
            }

        }
        System.out.println(c + "개 맞았습니다.");

    }

    public static void main(String[] args) {
        // 복권번호 6자리 입력 (1~45)


        int [] arr = new int[6];// 내가 숫자 넣을 배열
        int [] ran = new int []{0,0,0,0,0,0};
        printArr(InputNum(arr));


        printArr(Com(ran));

        XO(arr,ran);









    }
}

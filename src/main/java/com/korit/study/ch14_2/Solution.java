package com.korit.study.ch14_2;

import java.util.Scanner;

public class Solution {
    public static void main(String[] args) {

        int [] arr = new int[0];
//        for(int i = 0; i < arr.length; i++){
//            arr[i] = -1;
//        }
        Scanner sc = new Scanner(System.in);
        for(int i = 0; i < arr.length; i++){
            arr[i] = sc.nextInt();
        }
        int [] c = new int[arr.length];

        for(int i = 0; i < arr.length; i++){
            System.out.println(arr[i]);
        }
        /*
        for(int i = 0; i < arr.length; i++){
            if(arr[i] >= 0) {
                for(int j = 0; j < 1000; j ++){
                    if(arr[i] == j){
                        System.out.println(j);
                    }
                }


            }
        }
        */
    }
}

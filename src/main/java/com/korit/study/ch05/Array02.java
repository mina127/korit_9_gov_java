package com.korit.study.ch05;

public class Array02 {
    public static void main(String[] args) {
        int [][] n = {{1,2,3},{4,5,6},{7,8,9}};
        System.out.println(n[1][1]);
//        int n3 = new  int[][] {{1,2,3},{4,5,6},{7,8,9}}[1][1]; => 이것도 5나옴
        for(int i = 0 ; i < n.length; i++){
            for (int j = 0; j < n[i].length; j++){
                System.out.println(n[i][j]);
            }
        }
    }
}

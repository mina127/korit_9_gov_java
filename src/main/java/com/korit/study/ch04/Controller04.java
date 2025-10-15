package com.korit.study.ch04;

public class Controller04 {
    public static void main(String[] args) {
        for (int i = 0; i < 5; i++){

        }
        int i = 0;
        while(i < 5){
            i++;
        }
        for (i = 2; i <100 ; i++){
            if (i%4==0)
                System.out.println(i);
        }
        for (i = 0; i < 21 ; i++){
            int a = 1 + i;
            String str = a % 2 == 0 ? "짝" : "홀";
            System.out.println( a + " = " + str);
        }
        for (i = 1 ; i < 6; i ++){
            System.out.println(i);

        }
        for (i = 0; i < 5; i++){
            System.out.println(5 - i);
        }
//        for(i = 5; i >0 ; i --){
//            System.out.println(i);
//        }


    }


}

package com.korit.study.ch05;

public class RR {
    public static void main(String[] args) {
        int []grade = {1,2,3,1};
        String [] name = {"철수","영희","영철","길동"};
        String [] st = new String[0];
        for (int i = 0; i < name.length; i++){
            String [] r = new String[st.length + 1];

            for (int j = 0; j < st.length; j++){
                r[j] = st[j];

            }
            r[r.length - 1] = String.format("%s(%d)",name[i],grade[i]);
            st = r;
        }
        for (int i = 0; i <st.length; i++){
            System.out.println(st[i]);
        }


        int [] gg = {10000,20000,30000};
        double s = 0.15;
        int [] j =new int[3];
        for (int i = 0; i < j.length; i++){
            j[i] = (int)(gg[i] *(1 - s));


            System.out.println(j[i]);
        }



    }
}

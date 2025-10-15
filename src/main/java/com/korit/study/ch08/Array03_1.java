package com.korit.study.ch08;

public class Array03_1 {
    public static void main(String[] args) {
        //
        int [] n = new int[]{15,23,7,30,4,18};
        int 탐색횟수 = 0;
        int 찾은인덱스 = 0;
        //30 을 찾기 위한 탐색 시도가 몇번 있었는지와 30의 인덱스 위치 출력

        int i = 0;
        for(i = 0 ; i < n.length; i++){
            if (n[i] == 30){
                찾은인덱스 = i;

                break;
            }

        }
        탐색횟수 = i + 1;
        System.out.println("30이 있는 인덱스:"+찾은인덱스+" 탐색횟수:"+탐색횟수);

    }
}

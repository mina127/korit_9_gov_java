package com.korit.study.ch15;

public class 푸들 extends 강아지{
    푸들(String 이름){
        super(이름);// 부모객체

        System.out.println("푸들생성자:"+이름);
    }
    void 먹다(){
        System.out.println("먹다 오버라이드");
    }
}

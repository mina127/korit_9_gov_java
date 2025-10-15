package com.korit.study.ch18;

public abstract class 전자기기 implements 전원{
    private int 전압;

    public int get전압() {
        return 전압;
    }//전압이 private , 그래서 getter로 받아옴

    public 전자기기(int 전압) {
        this.전압 = 전압;
    }//받아온 접입은 전자기기에 할당해서 각각의 전자기기의 전압으로 연결

}

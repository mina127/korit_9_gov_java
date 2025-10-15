package com.korit.study.ch10;

public class ClassAMain {
    public static void main(String[] args) {
        ClassA a = new ClassA();
        a.name = "songmina";
        a.age = 23;
        ClassB b = new ClassB("songmina",23);
        ClassC c = new ClassC("mina",43);
        System.out.println(c.name + c.age);


    }
}

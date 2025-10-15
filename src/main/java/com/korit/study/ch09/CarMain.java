package com.korit.study.ch09;
class Car{
    String model;
    String color;


}
public class CarMain {
    public static void main(String[] args) {
        String model1 = "소나타";
        String color = "검정색";
        String model2 = "아반떼";
        String color2 = "파랑색";
        String[] models = new String[1000000];
        String[] colors = new String[1000000];
        Car c1 = new Car();
        c1.color = "검정색";
        c1.model = "소나타" ;
        Car c2 = new Car();
        c2.color = "파랑색";
        c2.model = "아반떼" ;

        Car c3 = new Car();
        c2.color = "파랑색";
        c2.model = "아반떼" ;








    }
}

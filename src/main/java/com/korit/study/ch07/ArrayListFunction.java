package com.korit.study.ch07;

import java.util.Scanner;

public class ArrayListFunction {
    public static String inputName(){
        Scanner sc = new Scanner(System.in);
        System.out.println("이름 입렵:");
        String name = sc.nextLine();
        return name;
    }
    public static String[] addToArray(String value, String[] currentArray){
        String []newArray = new String[currentArray.length + 1];//기존보다 하나 큰거 만듬
        for(int i = 0; i < currentArray.length; i++){
            newArray[i] = currentArray[i];
        }
        newArray[newArray.length - 1] = value;//마지막 인덱스의 이름 넣기
        return newArray;

    }
    public static void printName(String[] names){
        if (names.length == 0){
            System.out.println("등록된 이름이 없습니다.");
        } else{
            for (int i = 0; i < names.length; i++){
                System.out.println("이름(" + i + "):" + names[i]);
            }

        }

    }
    public static String[] addInputNameToNames(String[] names) {
        String name = inputName();
//
        return addToArray(name,names);



    }


    public static void main(String[] args) {
        String [] names = new String[0];// 변수의 배열의 주소가 들어가있다.


        printName(names);
        names = addInputNameToNames(names);
        printName(names);


        names = addInputNameToNames(names);
        printName(names);




    }
}

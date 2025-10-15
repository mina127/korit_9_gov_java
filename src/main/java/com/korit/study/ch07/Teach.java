package com.korit.study.ch07;

import java.lang.reflect.Array;
import java.util.Scanner;

public class Teach {
    public static void inputNum(){
        Scanner sc = new Scanner(System.in);
        int[] nums = new int[0];
        for(int i = 0; i < 6; i++){
            while(true){
                System.out.println((i + 1) + "번 숫자 입력:");
                int inputValue = sc.nextInt();
                if(inputValue > 0 && inputValue < 46){
                    boolean isFalse = false;
                    for(int j = 0; j < nums.length;j++){
                        if(nums[j] == inputValue){
                            isFalse = true;
                            break;
                        }
                    }
                    if(isFalse){
                        System.out.println("중복된번호힙니다.");
                        continue;
                    }

                    int[] newNums =new int[nums.length];
                    for(int j = 0; j<nums.length; j++){
                        newNums[j] = nums[j];
                    }
                    newNums[newNums.length - 1] = inputValue;
                    nums = newNums;
                    break;
                }
            }

        }
    }
    public static void main(String[] args) {

        int[] nums = new int[0];
        //nums = inputNum();
        for(int i = 0; i<nums.length; i++){
            System.out.println(nums[i]);
        }



    }
}

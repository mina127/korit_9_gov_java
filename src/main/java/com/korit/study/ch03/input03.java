package com.korit.study.ch03;

import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.lang.reflect.Array;
import java.util.Arrays;

public class input03 {
    public static void main(String[] args) throws IOException {//IO input/output 일때 예외가 발생할 수 있는데 이것에 대한 예외처리
//        InputStream inputStream = System.in;
//        InputStreamReader inputStreamReader = new InputStreamReader(inputStream);
//        BufferedReader br = new BufferedReader(inputStreamReader);
//        이걸 한줄로 쓰면
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
        String line = br.readLine();//scaner랑 다르게 예외처리 해줘야함
        String[] datas = line.split(" ");
        Arrays.stream(datas).forEach(System.out::println);
//        System.out.println(line);//실행속도 개빠름 이거써라





    }
}

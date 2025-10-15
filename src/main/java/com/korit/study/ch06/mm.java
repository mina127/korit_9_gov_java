package com.korit.study.ch06;

public class mm {
    // 2 - 1
    public static int add(int a, int b) {
        return a + b;
    }

    // 실수 2개를 더하는 함수를 오버로딩으로 작성하세요
    public static int add(double a, double b) {
        // 여기에 코드 작성
        return (int) (a + b);
    }

    // 정수 3개를 더하는 함수를 오버로딩으로 작성하세요
    public static int add(int a, int b, int c) {
        // 여기에 코드 작성
        return a + b + c;
    }

    // 2 - 2
    public static void printInfo(String name) {
        System.out.println("이름: " + name);
    }
    public static void printInfo(String name,int age) {
        System.out.println("이름: " + name +" 나이: " + age);
    }
    public static void printInfo(String name,int age,String s) {
        System.out.println("이름: " + name+" 나이: " + age + " 학교: " + s);

    }
    public static double celsiusToFahrenheit(double celsius) {
        return celsius * 9 / 5 + 32;
    }

    // 화씨를 섭씨로 변환하는 함수
    public static double fahrenheitToCelsius(double fahrenheit) {
        return (fahrenheit - 32) * 5 / 9;
    }

    // 섭씨 온도를 받아서 화씨로 변환한 후, 다시 섭씨로 변환하여
// 원래 값이 맞는지 확인하는 함수를 작성하세요
    public static void checkTemperatureConversion(double celsius) {
        // 여기에 중첩 함수 호출 코드 작성
        double t = celsiusToFahrenheit(celsius);
        double j = fahrenheitToCelsius(t);
        String st = j == celsius ? "맞다" : "아니다";
    }
    //public static int add(int a, int b) { return a + b; }
    public static int multiply(int a, int b) { return a * b; }
    public static int subtract(int a, int b) { return a - b; }

    // (a + b) * c - d 를 계산하는 함수를
// 위의 함수들을 이용해서 작성하세요
    public static int calculate(int a, int b, int c, int d) {
        // 여기에 중첩 함수 호출 코드 작성


        return (subtract(multiply(add(a,b),c),d));
    }


//    4-1
public class GradeSystem {
    // 평균을 계산하는 함수 (정수 2개)
    public static double average(int score1, int score2) {
        // 구현하세요
        return (score1 + score1) / 2;
    }

    // 평균을 계산하는 함수 (정수 3개) - 오버로딩
    public static double average(int score1, int score2, int score3) {
        // 구현하세요
        return (score1 + score1 +score3) / 3;
    }

    // 등급을 반환하는 함수
    public static char getGrade(double average) {
        // 90이상: A, 80이상: B, 70이상: C, 그 외: F
        // 구현하세요
        char s = average >= 90 ? 'A' : average >= 80 ? 'B' :
                average >= 70 ? 'C' : 'F';
        return s;
    }

    // 학생 정보를 출력하는 함수
    public static void printStudentInfo(String name, int score1, int score2, int score3) {
        // average()와 getGrade() 함수를 호출하여 학생 정보를 출력하세요
        // 출력 형식: "홍길동 학생의 평균: 85.0, 등급: B"
        double dd = average(score1,score2,score3);
        System.out.println(name + "학생의 평균 :" + dd + ", 등급: " + getGrade(dd));
    }
    public static void main(String[] args) {
        printStudentInfo("홍길동", 80, 85, 90);
        printStudentInfo("김철수", 95, 88, 92);
    }


}




}

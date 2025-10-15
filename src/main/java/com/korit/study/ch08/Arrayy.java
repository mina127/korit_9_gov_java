package com.korit.study.ch08;

public class Arrayy {
    public static void printInfo(String[] 이름,
                                 String[] 부서,
                                 String[] 직급, int index
                                 ){
        System.out.println(String.format("""
                name: %s
                department: %s
                grade: %s
                
                """,이름[index],부서[index],직급[index]));





    }
    public static void main(String[] args) {
        //배열은 왜쓸까?
        // -> 1. 묶어놓고 반복을 통해 순서대로 데이터를 사용하려고
        String [] arr1 = new String[]{"김민준","이서연","박지훈","최예나"};
        String [] arr2 = new String[]{"영업팀","마케팅팀","개발팀","인사팀"};
        String [] arr3 = new String[]{"사원","대리","과장","차장"};
        String name = "박지훈";
        int foundInt = -1;


    }
}

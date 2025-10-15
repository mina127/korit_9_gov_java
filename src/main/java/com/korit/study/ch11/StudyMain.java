package com.korit.study.ch11;

public class StudyMain {
    public static void main(String[] args) {

        //과목명 : 자바 기초
        //담당선생님이름 : 김준일
        //담당선생님 나이:
        //학생1의 id: 20250001
        //학생1의 이름:박재현
        //학생1의 나이:24
        //학생2의 id: 20250002
        //학생2의 이름:고대한
        //학생2의 나이:19
        //학생3의 id: 20250003
        //학생3의 이름:양재원
        //학생2의 나이:27
        //스터디 객체를 생성하시오.

        Student student1 = new Student(20250001,"박재현",24);
        Student student2 = new Student(20250002,"고대한",19);
        Student student3 = new Student(20250003,"양재원",27);
        Teacher tt = new Teacher("김준일",32);
        Subject sb = new Subject("자바기초",tt);
        Student[] stuArr = new Student[]{student1, student2, student3};
        Study std = new Study(sb,stuArr);
        StudyPrintService studyPrintService = new StudyPrintService();
//        studyPrintService.printInfoAll(study);




        System.out.print(String.format("""
        과목명: %s
        담당 선생님 이름: %s
        담당 선생님 나이: %s
        학생1 ID: %d
        학생1 이름: %s
        학생1 나이: %d
        학생2 ID: %d
        학생2 이름: %s
        학생2 나이: %d
        학생3 ID: %d
        학생3 이름: %s
        학생3 나이: %d
        """, sb.name, tt.name, tt.age, student1.id, student1.name, student1.age, student2.id,
                student2.name, student2.age, student3.id, student3.name, student3.age));


    }
}

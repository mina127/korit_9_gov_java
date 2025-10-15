package com.korit.study.ch02;

public class TT {
    public static void main(String[] args) {
        System.out.println("=== 급여 명세서 ===");// 문제 1
        int baseSalary = 4000000;    // 기본급
        System.out.println("기본급 : "+String.format("%,d",baseSalary)+"원");
        int workYears = 12;          // 근무년수
        int position = 3;            // 직급코드 (1:사원, 2:대리, 3:과장, 4:부장)
        String b = position ==1 ? "사원" :
                                position == 2 ? "대리":
                                position == 3 ? "과장":
                                position == 4 ? "부장": "";// 직급출력

        System.out.println("직급 : "+b);

        int overtimeHours = 15;      // 야근시간
        int zicsu = position ==1 ? zicsu = 0 :
                                position == 2 ? zicsu = 500000 :

                                position == 3 ? zicsu = 1000000 :

                                position == 4 ? zicsu = 2000000 : -1 ;

        System.out.println("직급수당: "+zicsu );
        double yearRate = workYears < 3 ?  0 :

                workYears > 4 && workYears < 8 ?

                         0.05 : workYears > 8 && workYears < 16 ? 0.1 : 0.2 ;

        int yearg = (int) (yearRate * baseSalary);


        System.out.println("연차수당: "+yearg );
        int npay = overtimeHours <= 10 ? 10000 * overtimeHours : (overtimeHours - 10) * 15000 + 10000 * 10;
        System.out.println("야근수당: "+npay );

        int bonus = position == 3 && workYears >=15 ? 500000 : 0 ;
        System.out.println("보너스: "+bonus );
        int total = baseSalary + zicsu + yearg + npay + bonus;
        System.out.println("총 지급액: "+total);


        int tax = total <= 5000000 ? (int)( total * 0.1 ): (int)(total *0.15);
        System.out.println("세금 : "+tax);
        System.out.println("실 수령액: "+ (total-tax));

//      문제 2

//        int level = 75;
//        int jobCode = 1;
//        int equipGrade = 4;
//        int skillPoints = 95;
//        // 직업명 계산
//        String jobName = jobCode == 1 ? "전사" : jobCode == 2 ? "마법사" :
//                jobCode == 3 ? "궁수" : jobCode == 4 ? "도적" : "";
//
//        // 직업별 계수 계산 (삼항 연산자 사용)
//        double jobMultiplier = jobCode == 1 ? 1.5 : jobCode == 2 ? 1.2 :
//                jobCode == 3 ? 1.3 : jobCode == 4 ? 1.1 : 0;
//
//        // 기본 능력치 계산
//        int baseStats = level * (int)jobMultiplier;
//        // 장비 보정 계산 (%)
//        double equipBonus = equipGrade == 1 ? baseStats * 0 : equipGrade == 2 ? baseStats / 10 :
//                equipGrade == 3 ? baseStats / 25 : equipGrade == 4 ? baseStats / 50 : equipGrade == 5 ? baseStats / 100 : 0;
//
//        // 스킬 보너스 계산 (최대 50%)
//        double skillBonus = ?;
//
//        // 직업 특성 보너스 계산
//        double jobSpecialBonus = ?;
//
//        // 최종 능력치 계산
//        int finalStats = ?;
//
//        // 전투력 등급 계산
//        String combatRank = ?;




        // 결과 출력
        System.out.println("=== 캐릭터 스탯 ===");
        // 출력 구현


    }
}

package com.korit.study.ch05;

public class uu {
    public static void main(String[] args) {
//        1번

        int [] arr1 = new int[] {10,20,30,40,50};
        for (int i = 0; i < arr1.length; i++){
            System.out.println(arr1[i]);
        }
//         2번
        int [] arr2 = new int[]{5,10,15,20,25};
        int r = 0;
        for (int i = 0; i < arr2.length; i++){
            r = r + arr2[i];

        }
        System.out.println("배열 요소들의 합:"+r);
//          3번
        int [] arr3 = new int[]{23,45,12,67,34,89,11};
        int t = 0;

        for (int i = 0; i < arr3.length; i++){
                //t = arr3[i - 1] > arr3[i] ? arr3[i - 1] : arr3[i];
            if (arr3[i] > t){
                t = arr3[i];
            }
        }
        System.out.println("배열의 최댓값:" + t);

//          4번
        int [] arr4 = new int[]{1, 2, 3, 4, 5, 6, 7, 8, 9, 10};
        int [] a = new int[arr4.length];
        System.out.print("짝수:");
        for (int i = 0; i < arr4.length; i++){
            if (arr4[i] % 2 == 0){
                a[i] =  arr4[i];

                System.out.print(a[i]+" ");
            }



        }
        System.out.println();
//        4번 다른 풀이
        int [] nums = {1,2,3,4,5,6,7,8,9,10};
        int [] evens = new int[0];
        for (int i = 0; i < nums.length; i++){
            if (nums[i] % 2 == 0){
                
            }
        }


//        5번
        int [] arr5 = new int[]{1, 2, 3, 4, 5};
        for (int i = 1; i <= arr5.length; i++){
            System.out.print(arr5[arr5.length - i]+ " ");

        }
        System.out.println();
//      6번
        int m = 0;
        int [] arr6 = new int[]{3, 7, 3, 9, 3, 1, 3, 5};

        for (int i = 0; i < arr6.length; i++){
            if (arr6[i] % 3 == 0)

                m++;


        }
        System.out.println("숫자 3의 개수: " + (m - 1));
//        7번

        int [] arr7 = new int[]{80, 90, 75, 85, 95};

        int s = 0;
        for(int i = 0; i < arr7.length; i++){
            s += arr7[i];
        }
        System.out.println(s/arr7.length);
//      8번
        System.out.print("합 배열:");
        int [] n1 = new int[]{1, 2, 3, 4, 5};
        int [] n2 = new int[] {6, 7, 8, 9, 10};
        int [] sum = new int[]{0,0,0,0,0};
        for (int i = 0; i < n1.length; i++){

            sum[i] = n1[i] + n2[i];
            System.out.print(sum[i] + " ");

        }
        System.out.println();

//        9번

        int [] ar = new int[]{45, 23, 67, 12, 89, 34, 78};
        int tam = 0;
        for (int i = 0; i < ar.length; i++){
            tam = ar[i] > tam ? ar[i]: tam;



        }
        System.out.println("최댓값:" + tam);


        int sss = 999;

        for (int i = 0; i < ar.length; i++){
            sss =  ar[i] < sss ? ar[i]: sss;

        }
        System.out.println("최솟값: " + sss);

//        10번 성적 등급 매기기
        int [] g = new int[]{85, 92, 78, 96, 88, 73, 99, 82};

        for (int i = 0; i < g.length; i++){
            String str = g[i] >= 90 ? "A" : g[i] >=80 ? "B" : g[i] >= 70 ?
                    "C" : "D";
            System.out.println("학생" + (i + 1) + " " + g[i] + "점 - " + str + "등급");

        }






//        other
        String [] names = new String[3];
        names[0] = "songmina";
        names[1] = "mina";
        names[2] = "min";
        for (int i = 0; i < names.length; i++){
            System.out.println(names[i]);
        }


        int[] nn = {1,2,3,1,2,3,1,3,3};
        int [] a1 = new int[0];
        int [] a2 = new int[0];
        int [] a3 = new int[0];

        for (int i = 0; i < nn.length; i++) {

            if(nn[i] == 1){
                int [] tt = new int[a1.length + 1];
                for (int j = 0; j < a1.length; j++){
                    tt[j] = a1[j];
                }
                tt[tt.length - 1] =nn[i];
                a1 = tt;


            }else if (nn[i] == 2) {
                int[] tt = new int[a2.length + 1];
                for (int j = 0; j < a2.length; j++) {
                    tt[j] = a2[j];
                }
                tt[tt.length - 1] = nn[i];
                a2 = tt;
            } else if (nn[i] == 3) {
                int[] tt = new int[a3.length + 1];
                for (int j = 0; j < a3.length; j++) {
                    tt[j] = a3[j];
                }
                tt[tt.length - 1] = nn[i];
                a3 = tt;
            }

        }







    }
}

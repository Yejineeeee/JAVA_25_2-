// 실습문제 3-2
package practice_2;

import java.util.Scanner;

public class second_exam {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.printf("금액을 입력하시오>> ");
        int money = sc.nextInt();

        int k = money / 1000; // 천원 단위로 환산

        int money_50 = k / 50;  // 5만원권
        k %= 50;  
        int money_10 = k / 10;  // 1만원권
        k %= 10;   
        int money_5  = k / 5;   // 5천원권
        k %= 5;    
        int money_1  = k;   // 1천원권

        System.out.printf("오만원권 %d매%n", money_50);
        System.out.printf("만원권 %d매%n",   money_10);
        System.out.printf("오천원권 %d매%n", money_5);
        System.out.printf("천원권 %d매%n",   money_1);

        sc.close();
    }
}

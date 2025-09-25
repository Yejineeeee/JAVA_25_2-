package prac_4;

import java.util.Scanner;

public class fourth_exam {

	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
		System.out.println("---------------------------------");
		System.out.println("1. 예금 | 2. 출금 | 3. 잔고 | 4. 종료");
		System.out.println("---------------------------------");
		int cmd = 0;
		int money_i = 0;
		int money_u = 0;
		int total = 0;
		
		while(cmd != 4) {
			System.out.printf("선택> ");
			cmd = sc.nextInt();
			
			if (cmd == 1) {
				System.out.printf("예금액> ");
				money_i = sc.nextInt();
				total += money_i;
				System.out.println();
			} else if (cmd == 2) {
				System.out.printf("출금액> ");
				money_u = sc.nextInt();
				total -= money_u;
				System.out.println();
			} else if (cmd == 3) {
				System.out.printf("잔고> ");
				System.out.println(total);
			}
			System.out.println();
			System.out.println("---------------------------------");
		}
		System.out.println("\n프로그램 종료");
		
		sc.close();
	}

}

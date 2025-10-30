package assigment_2;

import java.util.Scanner;

public class first {

	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
		int[] num = new int[5];
		
		System.out.println("양수 5개를 입력하세요.");
		
		for (int i = 0; i < 5; i++) {
			num[i] = Integer.parseInt(sc.nextLine());
		}
		
		int max = num[0];
		
		for (int i = 1; i < 5; i++) {
			if (num[i] > max) {
				max = num[i];
			}
		}
		
		System.out.println("가장 큰 수는 " + max + "입니다.");
		
		sc.close();

	}

}

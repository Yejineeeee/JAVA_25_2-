// 실습문제 3-1

package practice_1;

import java.util.Scanner;

public class first_exam {

	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
		
		System.out.printf("2자리 정수 입력(10~99) >> ");
		int s = sc.nextInt();
		int k = s % 10;
		int b = s / 10;
		
		if (k == b) {
			System.out.println("yes! 10의 자리와 1의 자리가 같습니다.");
		} else {
			System.out.println("no! 10의 자리와 1의 자리가 다릅니다.");
		}
	}

}

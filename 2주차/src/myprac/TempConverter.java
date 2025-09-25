package myprac;

import java.util.Scanner;

public class TempConverter {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Scanner scanner = new Scanner(System.in);
		double a = scanner.nextDouble();
		double b = (a - 32.0) / 1.8;
		
		System.out.println("화씨 " + a + "도는 섭씨 " + b + "도입니다.");
	}

}

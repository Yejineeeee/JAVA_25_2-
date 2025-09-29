package prac_3;

import java.util.Scanner;

public class exam_3 {

	public static void main(String[] args) {
		boolean run = true;
		int studentNum = 0;
		int[] scores = null; // 배열이 생성되지 않은 상태
		Scanner scanner = new Scanner(System.in);
		
		while(run) {
		System.out.println("------------------------------------------------------");
		System.out.println("1. 학생수 | 2. 점수 입력 | 3. 점수 리스트 | 4. 분석 | 5. 종료");
		System.out.println("------------------------------------------------------");
		System.out.printf("선택> ");
		
		int selectNo = Integer.parseInt(scanner.nextLine());
		

		
		if (selectNo == 1) {
			System.out.printf("학생 수> ");
			studentNum = Integer.parseInt(scanner.nextLine());
			scores = new int[studentNum]; 
		} else if (selectNo == 2) {
			for (int i = 0; i < studentNum ; i++) {
				System.out.printf("scores[" + i + "]> ");
				scores[i] = Integer.parseInt(scanner.nextLine());
			}
		} else if (selectNo == 3) {
			for (int i = 0; i < studentNum; i++) {
				System.out.println("scores[" + i + "]> " + scores[i]);
			}
		} else if (selectNo == 4) {
			int max = 0;
			double total = 0;
			
			for (int j = 0; j < studentNum; j++) {
				total += scores[j];
				if (max < scores[j]) {
					max = scores[j];
				}
			}
			
			double avg = total / studentNum; 
			System.out.println("최고 점수: " + max);
			System.out.println("평균 점수: " + avg);
		} else if (selectNo == 5) {
			run = false;
		}
		}
		
		System.out.println("프로그램 종료");
		scanner.close();
	}

}

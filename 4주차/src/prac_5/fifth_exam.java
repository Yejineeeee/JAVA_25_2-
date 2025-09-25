package prac_5;

import java.util.Scanner;

public class fifth_exam {

	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
		
		int cmd = 6;
		
		int step = 0;
		int step_t = 0;
		
		int arm = 0;
		int arm_t = 0;
		
		int t = 0;
		int t_t = 0;
		
		int by = 0;
		int by_t = 0;
		
		
		while(cmd != 0) {
			System.out.printf("항목을 선택하세요. 1=걷기 2=팔굽혀펴기 3=턱걸이 4=자전거타기 5=출력 0=종료 >> ");
			cmd = sc.nextInt();
			
			if (cmd == 1) {
				System.out.printf("걸은 스텝수를 입력하세요 >> ");
				step = sc.nextInt();
				step_t += step;
			} else if (cmd == 2) {
				System.out.printf("팔굽혀펴기 횟수를 입력하세요 >> ");
				arm = sc.nextInt();
				arm_t += arm;
			} else if (cmd == 3) {
				System.out.printf("턱걸이 횟수를 입력하세요 >> ");
				t = sc.nextInt();
				t_t += t;
			} else if (cmd == 4) {
				System.out.printf("자전거타기 시간을 분으로 입력하세요 >> ");
				by = sc.nextInt();
				by_t += by;
			} else if (cmd == 5) {
				System.out.printf("운동 현황: 걷기 %d보, 팔굽혀펴기 %d개, 턱걸이 %d개, 자전거타기 %d분\n", step_t, arm_t, t_t, by_t);
			}
		}
		System.out.println("종료합니다");
		
	}

}

package ass_2;

import java.util.Scanner;

public class ass_second {

	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
		
		String id = "stu01";
		
		int pass = 2468;
		boolean ok = false;
		int fal = 0;
		
		while (ok = true) {
			System.out.println("회원 ID>> ");
			String id_p = nextLine();
			
			if (id_p.equals(id)) {
				System.out.println("대여 비밀번호>> ");
				int pass_p = sc.nextInt();
				
				if (pass_p == pass) {
					System.out.println("인증 성공입니다. 대여 서비스를 이용할 수 있습니다.\n");
				} 
			} else {
				fal++;
				System.out.printf("ID가 틀렸습니다. (오류 %d회", fal);
			}
		}

	}

}

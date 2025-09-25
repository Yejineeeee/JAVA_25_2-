package prac_1;

public class first_exam {

	public static void main(String[] args) {
			System.out.println("로또 번호를 출력합니다");

			for (int i = 0; i < 6; i++) {
				int n = (int)(Math.random() * 45) + 1;
				System.out.printf("%d ", n);
				}
		}

	}

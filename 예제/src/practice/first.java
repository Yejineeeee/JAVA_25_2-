package practice;

public class first {

	public static void main(String[] args) {
		int result = 0;
		
		for (int i = 0; i < 100; i++) {
			if (i % 3 == 0) {
				result += i;
			}
		}
		System.out.println("총합은"+result+"입니다.");
	}

}

package prac_1;

public class exam_1 {

	public static void main(String[] args) {
		int[] array = {1, 5, 3, 8, 2};
		
		int max = array[0];
		
		for (int i = 0; i < 5; i++) {
			if (max < array[i]) {
				max = array[i];
			}
		}
		System.out.println("최댓값은 " + max + "입니다.");
	}

}

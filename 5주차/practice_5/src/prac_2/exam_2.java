package prac_2;

public class exam_2 {

	public static void main(String[] args) {
		int[][] array = { {95, 86}, 
				  {83, 92, 96},
				  {78, 83, 93, 87, 88} };

		int total = 0;
		int num = 0;

		for (int i = 0; i < array.length; i++) {
			for (int j = 0; j < array[i].length; j++) {
				total += array[i][j];
				num += 1;
			}
		}
		System.out.println("전체 항목의 합은 " + total + "입니다.");
		System.out.printf("평균값은 %d입니다.", total / num);

	}

}

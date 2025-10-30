package assigment_2;

import java.util.Scanner;


public class Bookstore {
	 static final int MAX = 10;
	 static Book[] Booklist = new Book[MAX];
	 static int num = 0;
	 static Scanner sc = new Scanner(System.in);
	    
	public static void first() {
		if (num >= Booklist.length) {
			System.out.println("더 이상 입력할 수 없습니다."); 
			return;
           }
			
		System.out.printf("제목>> ");
		String title = sc.nextLine();
			
		System.out.printf("저자>> ");
		String author = sc.nextLine();
			
		System.out.printf("가격>> ");
		int money = Integer.parseInt(sc.nextLine());
			
		System.out.printf("개수>> ");
		int number = Integer.parseInt(sc.nextLine());
			
		Booklist[num++] = new Book(title, author, money, number);
	}
	
	public static void second() {
		System.out.printf("삭제할 도서 제목>> ");
		String title = sc.nextLine();
		
		int line = -1;
		
		for (int i = 0; i < num; i++) {
			if (Booklist[i] != null && Booklist[i].title.equals(title)) {
				line = i;
				break;
			}
		}
		
		if (line == -1) {
			System.out.println("책을 찾을 수 없습니다");
		} else {
			for (int i = line; i < num - 1; i++) {
				Booklist[i] = Booklist[i+1];
			}
			Booklist[num - 1] = null;
			System.out.println("삭제 되었습니다.");
			num--;
		}
	}
	
	public static void third() {
		int total = 0;
		
		for (Book bo : Booklist) {
			if (bo == null) {
				continue;
			}
			System.out.printf("%s, %s, %d원, %d권\n", bo.title, bo.author, bo.price, bo.number);
			total += bo.number * bo.price;
		}
		System.out.printf("총액 %d원\n", total);
	}
	
	public static void main(String[] args) {
		Boolean run = true;
		System.out.println("책방 프로그램을 시작합니다.");
		
		while(run) {
			System.out.printf("1=입력 2=삭제 3=출력 4=종료>> ");
			String cmd = sc.nextLine();
			
			if (cmd.equals("1")) {
				first();
			} else if (cmd.equals("2")) {
				second();
			} else if (cmd.equals("3")) {
				third();
			} else if (cmd.equals("4")) {
				System.out.println("프로그램을 종료합니다");
				run = false;
			}
		}
		sc.close();
	}

}

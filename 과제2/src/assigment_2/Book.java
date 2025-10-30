package assigment_2;

public class Book {

	// 필드
	String title, author;	// 도서명, 저자명
	int price, number;	// 가격, 개수
	
	// 생성자
	public Book (String title) {
		this(title, "작자미상", 0, 0);
	}
	
	public Book (String title, String author, int price, int number) {
		this.title = title;
		this.author = author;
		this.price = price;
		this.number = number;
	}
}

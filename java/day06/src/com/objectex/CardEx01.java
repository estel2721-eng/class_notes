package com.objectex;

public class CardEx01 {

	public static void main(String[] args) {
		// 클래스 변수는 객체 생성 없이 접근이 가능하다.
		System.out.println("Card.width : " + Card.width);
		System.out.println("Card.height : " + Card.height);

		// 인스턴스 변수는 객체가 생성한 후 접근이 가능하다.
		Card c1 = new Card();
		c1.kind = "Heart";
		c1.num = 7;

		Card c2 = new Card();
		c2.kind = "Space";
		c2.num = 4;

		System.out.println("c1은 " + c1.kind + ", " + c1.num + "이며 크기는 (" + c1.width + "," + c1.height + ")");
		System.out.println("c2는 " + c2.kind + ", " + c2.num + "이며 크기는 (" + c2.width + "," + c2.height + ")");

		c1.width = 50;
		c1.height = 80;
		
		System.out.println("c1은 " + c1.kind + ", " + c1.num + "이며 크기는 (" + c1.width + "," + c1.height + ")");
		System.out.println("c2는 " + c2.kind + ", " + c2.num + "이며 크기는 (" + c2.width + "," + c2.height + ")");
	}
}

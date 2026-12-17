package com.objectex;

/*
 * 모듈화
 */

public class BookMain {

	public static void main(String[] args) {
		// 객체 선언
		Book book = new Book();
		// Book book;
		// book = new book();
		
		book.setTitle("홍길동전"); // 제목 바꾸기

		System.out.println(book.toString()); // toString 

		System.out.println("도서명 : " + book.getTitle());
		System.out.println("저자명 : " + book.getWriter());
		System.out.println("isbn : " + book.getIsbn());

	}

}

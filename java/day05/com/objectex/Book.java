package com.objectex;

/*
 * 객체 지향 언어
 * 	- 코드의 재사용이 높다.
 * 	새로운 코드를 작성할 때 기존의 코드를 이용하여 쉽게 작성할 수 있다.
 * 	- 코드의 관리가 용이하다.
 * 	코드간의 관계를 이용하여 적은 노력으로 쉽게 코드를 변경할 수 있다.
 * 	- 신뢰성이 높은 프로그래밍을 가능하게 한다.
 * 	변경제어자와 메소드를 이용하여 데이터를 보호하고 올바른 값을 유지하도록 하며,
 * 	코드의 중복을 제거하여 코드의 불일치로 인한 오동작을 방지할 수 있다.
 * 
 * 	객체 지향의 가장 큰 장점 : 코드의 재사용(상속)이 높고 유지보수가 용이하다.
 * 
 * 	객체 지향의 3대 특징
 * 		1. 캡슐화(정보은닉) 
 * 		2. 상속
 * 		3. 다형성
 * 	클래스와 객체의 정의ㅗ아 용도
 * 	클래스의 정의 : 객체를 정의해 놓은 것
 * 	클래스의 용도 : 객체를 생성하는 데 사용됨
 * 	
 * 	객체의 정의 : 실제로 존재하는 사물이나 개념을 의미한
 * 	객체의 용도 : 객체가 가지고 있는 속성 (멤버필드, 멤버변수) 과 기능(메서드,함수)에 따라 다름
 * 
 * 	유형의 객체 : 책상, 의자, 컴퓨터, 자동차, TV 와 같은 사물 의미
 * 	무형의 객체 : 수학공식, 프로그램 에러와 같은 논리 개념
 * 
 * 	클래스와 객체와의 관계: 객체의 설계도가 클래스임
 * 	클래스 ---------------------> 객체
 * 	와플틀 						와플
 * 	붕어빵틀 						붕어빵
 * 	설계도 						제품
 * 	건축 설계도 					건축물
 * 	
 * 	클래스 구조
 *  클래스의 헤더
 * 	접근 제한자(public, default) 클래스의 종류(abstract) class 클래스명
 *  1. 접근 제한자 : 현재 클래스를 생성하고 사용하는데 있어 제한을 둔다는 의미
 *  	public, default(접근 제한자 위치에 아무것도 기입하지 않는다.) 
 * 	2. 클래스의 종류 : final, abstract(추상) 등 어떤 클래스인지 알려주는 수식어
 * 	
 * 	클래스의 구성요소
 * 	
 *  멤버 필드
 * 	1. 변수, 상수
 * 	2. 객체가 만들어질 때 특징적인 속성을 저장하는 것
 * 	3. static (공유) 변수, instance(객체) 변수, 상수
 * 	
 *  멤버 메소드
 *  1. 특정한 일을 수행하는 기능(행위), 동작을 의미함
 *  2. static method, instance method
 *
 */
public class Book {
	//

	// 멤버 필드(변수, 속성)
	private String title; // 제목
	private String writer; // 저자
	private int price; // 가격
	private int nowPage; // 현재 페이지
	private String isbn; // 일련번호

	public Book() { // 생성자(기본생성자 : 매개 변수가 없는 생성자)
		// 생성자의 목적 -> 클래스 변수의 초기화를 하기 위해
		title = "어린왕자";
		writer = "가길동";
		price = 14000;
		nowPage = 6;
		isbn = "12345-78910";

	}

	@Override
	public String toString() {
		return "도서명 : " + title + "\n저자명 : " + writer + "\n가격 : " + price + "\n";
	}

	public void setTitle(String title) {
		this.title = title;
	}

	public String getTitle() {
		return title;
	}

	public String getWriter() {
		return writer;
	}

	public int getPrice() {
		return price;
	}

	public int getNowPage() {
		return nowPage;
	}

	public String getIsbn() {
		return isbn;
	}

	// 멤버 메소드(함수, 기능, 행위, 동작)
	public void nextPage() { // 다음 페이지
		nowPage++;
	};

	public void prevPage() { // 이전 페이지
		nowPage--;
	}
}

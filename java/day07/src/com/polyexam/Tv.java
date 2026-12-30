package com.polyexam;

public class Tv extends Product {

	public Tv() { // Tv 가격을 100만원으로 한다.
		// 부모 클래스의 생성자를 호출하여 초기화한다 가격을 결정한다.
		super(100);
	}

	@Override
	public String toString() {
		// toString() : Object 클래스의 toString() 메소드를 오버라이딩했음
		return "Tv";
	}

}

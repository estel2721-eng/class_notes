package com.objectex;

class Aaa {

	/*
	 * 접근제어자(Access Modifier)
	 *
	 * public : 모든 곳에서 접근 가능 protected : 같은 패키지 + 다른 패키지의 자식 클래스(조건부) default : 같은
	 * 패키지 내부에서 접근 가능 private : 자신의 클래스 내부에서 접근 가능
	 */

	// 인스턴스 변수(필드) 선언
	// private으로 선언했기 때문에 외부 클래스에서 직접 접근 불가능
	// int형 인스턴스 변수의 기본값은 0

	private int a;

	/*
	 * Getter와 Setter
	 *
	 * private으로 선언한 변수에 외부에서 간접적으로 접근할 수 있도록 만든 메서드
	 *
	 * Getter : 변수의 값을 가져오는 메서드 Setter : 변수의 값을 변경하는 메서드
	 */

	// Getter
	public int getA() {
		return a; // 현재 객체의 인스턴스 변수 a의 값을 반환
	}

	// Setter
	public void setA(int a) {
		// this : 현재 메서드를 호출한 객체 자신
		// a : 외부에서 전달받은 매개변수
		// 매개변수의 값을 인스턴스 변수에 저장
		this.a = a;
	}

	// 정수형 매개변수 b를 전달받고
	// 정수 0을 반환하는 일반 인스턴스 메서드
	public int aa(int b) {
		return 0;
	}
}

public class Exam_2 {
	public static void main(String[] args) {

		// Aaa 클래스의 인스턴스 생성
		// Aaa : 참조변수의 자료형
		// aa : 참조변수의 이름
		// new Aaa() : 인스턴스 생성 및 생성자 호출
		Aaa aa = new Aaa();

		// Setter 호출
		// 매개변수로 10을 전달
		// 인스턴스 변수 a에 10을 저장
		aa.setA(10);

		// Getter 호출
		// 인스턴스 변수 a의 값을 반환받아 출력
		System.out.println(aa.getA());

		// Setter를 호출하여 기존 값을 20으로 변경
		aa.setA(20);

		// 변경된 인스턴스 변수 a의 값을 반환받아 출력
		System.out.println(aa.getA());
	}
}
package com.objectex;

// 부모 클래스(Super Class)
class Aa {

	/*
	 * 
	 * 오버로딩(Overloading): 같은 이름의 메서드를 여러 개 정의하는 것
	 *
	 * 오버로딩 성립 조건 
	 * 1. 메서드 이름이 동일해야 한다. 
	 * 2. 매개변수의 타입, 개수 또는 타입의 순서가 달라야 한다. 
	 * 3. 반환 타입만 다른 경우에는 성립하지 않는다.
	 * 
	 */

	// int형 매개변수
	public int aa(int b) {
		return 0;
	}

	// double형 매개변수
	public double aa(double a) {
		return 1;
	}

	// int형 매개변수
	public int aa(int b, int c) {
		return 2;
	}

	// 세 메서드의 이름은 모두 aa로 동일하지만
	// 매개변수의 타입이나 개수가 다르므로
	// 오버로딩이 성립한다.
}

// 자식 클래스(Sub Class)
// extends : 부모 클래스의 멤버를 상속받기 위한 키워드
// Bb 클래스는 Aa 클래스를 상속받는다.
class Bb extends Aa {

	/*
	 * 오버라이딩(Overriding) : 메서드 재정의
	 * 부모 클래스로부터 상속받은 메서드를 자식 클래스에서 자신의 목적에 맞게 재정의하는 것
	 *
	 * 오버라이딩 성립 조건 
	 * 1. 상속 관계가 존재해야 한다. 
	 * 2. 메서드 이름이 동일해야 한다. 
	 * 3. 매개변수의 타입, 개수, 순서가 동일해야 한다. 
	 * 4. 반환 타입이 동일하거나 허용되는 하위 참조 타입이어야 한다. 
	 * 5. 부모 메서드보다 접근 범위를 좁힐 수 없다.
	 */

	@Override // 오버라이딩 여부를 컴파일러가 검사
	public int aa(int b) {

		// 부모 클래스에서는 0을 반환하지만
		// 자식 클래스에서는 100을 반환하도록 재정의
		return 100;
	}

	// 재정의하지 않은 나머지 메서드는
	// 부모 클래스로부터 상속받아 그대로 사용한다.
}

public class Exam_1 {
	public static void main(String[] args) {

		// Aa aa; // 참조변수 선언
		// aa = new Aa(); // 인스턴스 생성 및 참조값 대입

		// 부모 클래스의 인스턴스 생성
		Aa aa = new Aa();
		// 자식 클래스의 인스턴스 생성
		Bb bb = new Bb();

		// 부모 클래스의 메서드 호출
		// 오버로딩
		System.out.println(aa.aa(10)); // 0
		System.out.println(aa.aa(3.14)); // 1.0
		System.out.println(aa.aa(10, 20)); // 2

		// 자식 클래스의 메서드 호출

		// 오버라이딩된 메서드 호출
		System.out.println(bb.aa(10)); // 100
		// 부모 클래스로부터 상속받은 메서드 호출
		System.out.println(bb.aa(3.14)); // 1.0
		System.out.println(bb.aa(10, 20)); // 2
	}
}
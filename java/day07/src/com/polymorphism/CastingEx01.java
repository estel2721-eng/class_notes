package com.polymorphism;

public class CastingEx01 {
	public static void main(String[] args) {
		Car car = null;
		// Car fe1 = new FireEngine();
		
		FireEngine fe1 = new FireEngine();
		FireEngine fe2 = null;
		// Car 부모 클래스에 접근가능한 멤버는 필드
		fe1.water();

		// 업캐스팅 (자동 형변환)
		car = fe1; // 조상 타입 < --- 자손타입

		// car.water();
		// Car 타입의 참조변수로는 water() 메소드를 호출할 수 없다.

		fe2 = (FireEngine) car; //자손 타입 <---- 조상타입
		fe2.water();

	}
}

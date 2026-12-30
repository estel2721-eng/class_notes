package com.polymorphism;

public class CastingEx02 {
	public static void main(String[] args) {
		Car car = new Car();
		Car car2 = null;
		FireEngine fe = null;

		car.drive();
		// 컴파일은 되지만 실행시에는 에러가 남
		fe = (FireEngine) car; 
		// fe.drive();

		car2 = fe;
		// car2.drive();
		
		// 에러가 나는 이유
		// 참조변수 car 가 참조하고 있는 인스턴스가
		// Car 타입 이기 때문에 에러가 남
		
		// 즉 부모타입의 인스턴스를 자식 타입의 
		// 참조변수로 참조하는 것을 허용하지 않기 때문임
		
		/*
		 * 서로 상속관계에 있는 타입간의 형변환은 
		 * 양방향이 자유롭게 수행될 수 있으나
		 * 참조 변수가 가리키는 인스턴스의 자식 
		 * 타입으로 형변환은 허용하지 않는다. 
		 * 
		 * 그래서 참조변수가 가리키는 인스턴스의 타입이
		 * 무엇인지 확인하는 것이 중요함
		 */
	}
}

package com.inherex;

/*
 * 상속관계에서의 생성자 : super()
 * - 자식의 기본생성자에는 super()가 생략 되어 있음
 * - 객체 생성시 무조건 부모 클래스부터 생성이 됨
 * - 즉, 부모의 생성자를 무조건 먼저 호출함
 * - 자식 생성자 this() 부모 생성자 super() 는
 *   생성자의 가장 위에 명시해야함
 */
class Parent {
	public Parent(int x) {
		System.out.println("부모 클래스의 생성자 : " + x);
	}
}

class Child extends Parent {
	public Child(int x) {
		super(10);
		System.out.println("자식 클래스의 생성자 : " + x);
	}
}

public class SuperExam01 {
	public static void main(String[] args) {
		Child ch = new Child(10);
	}
}

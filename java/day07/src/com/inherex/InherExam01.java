package com.inherex;

/*
 * 상속 시 주의 사항
 *
 * - 부모 클래스와 자식 클래스의 멤버 변수 이름이 같으면
 *   부모 클래스의 멤버 변수가 가려진다.
 *   부모 클래스의 접근 가능한 멤버 변수를 사용하려면
 *   super 키워드를 사용한다.
 *
 * - 메서드 이름이 같더라도 매개변수의 개수나 타입 등이
 *   다르면 오버로딩이 가능하다.
 */

// 부모 클래스
class SuperEx02 {

	protected double area;
	private String title;

	// 매개변수가 없는 생성자
	public SuperEx02() {
		System.out.println("인자가 없는 기본 생성자");
	}

	// 매개변수가 있는 생성자
	public SuperEx02(String title) {
		this.title = title;
	}

	public void write() {
		System.out.println(title + " : " + area);
	}
}

// 자식 클래스 - 사각형
class Rect1 extends SuperEx02 {

	private int w, h;

	public Rect1() {
		super();
	}

	public void calc(int w, int h) {
		this.w = w;
		this.h = h;

		area = this.w * this.h;

		write();
	}

	@Override
	public void write() {
		System.out.println("w : " + w + ", h : " + h);
		System.out.println("사각형 : " + area);
	}
}

// 자식 클래스 - 원
class Circle extends SuperEx02 {

	public Circle(String title) {
		super(title);
	}

	public void calc(int r) {
		area = r * r * Math.PI;

		write();
	}
}

// 실행 클래스
public class InherExam01 {

	public static void main(String[] args) {

		Rect1 r1 = new Rect1();
		Circle r2 = new Circle("원");

		r1.calc(10, 5);
		r2.calc(30);
	}
}
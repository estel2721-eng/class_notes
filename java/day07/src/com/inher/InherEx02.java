package com.inher;

class SuperEx01 {
	protected double area;
	// protected : 자식 클래스, 동일 패키지내에서만 접근이 가능함

	public SuperEx01() {
		System.out.println("Super Class");
	}

	public void write(String title) {
		System.out.println(title + " : " + area);
	}
}

public class InherEx02 extends SuperEx01 {
	public InherEx02() {
		System.out.println("Sub Class");
	}

	public void circle() {
		int r = 10;
		super.area = (double) r * r * 3.14;
		write("원 ");
	}

	public void rect() {
		int w = 20, h = 15;
		area = w * h;
		write("사각형 ");
	}

	public static void main(String[] args) {
		InherEx02 i2 = new InherEx02();
		i2.circle();
		i2.rect();
	}
}

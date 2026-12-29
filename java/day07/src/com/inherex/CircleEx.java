package com.inherex;

class PointEx {
	private int x;
	private int y;

	public PointEx() {
	}

	public PointEx(int x) {
		this.x = x;
	}

	public PointEx(int x, int y) {
		this(x); // 현재 객체의 매개변수를 가지고 있는 생성자를 호출
		this.y = y;
	}

	public int getX() {
		return x;
	}

	public void setX(int x) {
		this.x = x;
	}

	public int getY() {
		return y;
	}

	public void setY(int y) {
		this.y = y;
	}

	public void display() {
		System.out.println("x의 값 : " + x);
		System.out.println("y의 값 : " + y);
	}
}

public class CircleEx extends PointEx {
	private int r;

	public CircleEx(int x) {
		super(x);
		r = 1;
	}

	public CircleEx(int x, int y) {
		super(x, y); // 매개변수를 가지고 있는 부모의 생성자를 호출
		r = 2;
	}

	public CircleEx(int x, int y, int r) {
		super(x, y);
		this.r = r;
	}

	public int getR(int r) {
		return r;
	}

	// 수정 코드
	public int getR() {
		return r;
	}

	public void setR(int r) {
		this.r = r;
	}

	@Override
	public void display() {
		super.display();
		System.out.println("r의 값 : " + r);
	}

	public static void main(String[] args) {
		CircleEx cc = new CircleEx(10, 20, 30);
		cc.display();
	}
}

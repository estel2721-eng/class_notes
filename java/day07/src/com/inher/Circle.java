package com.inher;

public class Circle extends Shape {
	Point center;
	int r;

	public Circle() {
		// 원의 원점 좌표가 0,0이고, 반지름이 100인 원
		this(new Point(0, 0), 100);
	}

	public Circle(Point center, int r) {
		this.center = center;
		this.r = r;
	}

	@Override
	public void draw() {
		System.out.printf("[center = (%d,%d), r=%d, color = %s]\n", center.x, center.y, r, color);
	}
}

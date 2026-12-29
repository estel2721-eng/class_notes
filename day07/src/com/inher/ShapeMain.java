package com.inher;

public class ShapeMain {

	public static void main(String[] args) {
		Circle c = new Circle(new Point(150, 150), 50);
		c.draw();

		Point[] p = { new Point(100, 100), new Point(140, 50), new Point(200, 150) };

		Triangle t = new Triangle(p);
		t.draw();
	}

}

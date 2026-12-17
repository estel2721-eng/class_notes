package com.objectex;

public class CircleMain {

	public static void main(String[] args) {
		Circle pizza = new Circle();
		pizza.radius = 10; // 피자의 반지름
		pizza.name = "자바 피자"; // 피자의 이름
		double area = pizza.getArea(); // 피자의 크기(면적)
		System.out.println(pizza.name + "의 크기는" + area);
		System.out.println();
		Circle donut = new Circle();
		donut.name = "자바 도넛";
		area = donut.getArea();
		System.out.println(donut.name + "의 크기는 " + area);
	}

}

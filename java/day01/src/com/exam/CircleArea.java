package com.exam;
// 문제) 원의 넓이를 구하는 프로그램
public class CircleArea {

	public static void main(String[] args) {
		/*
		 * 상수는 값이 한번 초기화되면 더 이상 변경할 수 없음
		 * 변수는 값을 변경할 수 있으나, 자료형 앞에 final 을 붙이면 변경 불가능
		 */
		
		final double PI = 3.14;
		double radius = 10;
		double area = radius * radius * PI;
		System.out.println("원의 면적 : "+ area);
	}

}

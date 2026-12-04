package com.ioex;

// Xpr 연산자를 이용하여 두 변수의 내용을 바꿔라
public class XorEx {
	public static void main(String[] args) {
		int x = 20, y = 34;
		System.out.printf("x : %d, y : %d%n", x, y);
		
		//연산 및 처리
		x= x^y;
		y= x^y;
		x= x^y;
		
		int temp;
		temp = x;
		y = temp;
		
		System.out.printf("x : %d, y : %d%n", x, y);
		
	}
}

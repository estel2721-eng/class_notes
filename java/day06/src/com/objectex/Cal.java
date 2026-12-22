package com.objectex;

/*
 * 사칙연산을 메서드를 활용하여 프로그램을 구현하시오.
 * 
 * 첫번째 정수 : 10
 * 연산자 [+,-,*,%]: +
 * 두번째 정수 : 5
 * 
 * 10+ 5 = 15
 */
import java.io.*;

public class Cal {

	public static int add(int x, int y) {
		return x + y;
	}

	public static int sub(int x, int y) {
		return x - y;
	}

	public static int multi(int x, int y) {
		return x * y;
	}

	public static int division(int x, int y) {
		return x / y;
	}

	public static int per(int x, int y) {
		return x % y;
	}

	public static void display(int a, char b, int c, int d) {
		System.out.println();
		System.out.printf("%d %c %d = %d%n", a, b, c, d);
	}
}

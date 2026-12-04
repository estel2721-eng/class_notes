package com.operex;

public class OperatorEx05 {
	public static void main(String[] args) {
		char a = 'a';
		char d = 'd';
		char zero = '0';
		char two = '2';

		System.out.printf("'%c'-'%c'= %d\n", d, a, d - a);
		System.out.printf("'%c'-'%c'= %d\n", two, zero, two - zero);
		System.out.printf("'%c' = %d\n", a, (int) a);
		System.out.printf("'%c' = %d\n", d, (int) d);
		
		//사칙연산의 피연산자로 숫자뿐만이 아니라 문자도 가능하다.
		
	}
}

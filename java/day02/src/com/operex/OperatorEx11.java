package com.operex;

/*
 * 삼항 연산자
 * 
 * 조건항 ? 항 1(조건이 true일 때) : 형2(조건이 false) 일 때
 * 
 */
public class OperatorEx11 {
	public static void main(String[] args) {
		int a = 20, b = 30, max;

		max = a > b ? ++a : ++b;

		System.out.println("max :" + max);
		System.out.println("a : " + a);
		System.out.println("b : " + b);
	}
}

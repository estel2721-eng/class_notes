package com.operex;

public class OperatorEx04 {
	public static void main(String[] args) {
//		int a = 1_000_000; // 1,000,000
//		int b = 2_000_000;
//
//		long c = (long) a * b;
//		System.out.println(c);

		/*
		 * 2,000,000,000,000 -> 전혀 다른 결과 출력 
		 * 이유 - int 와 int 연산결과는 int 형이기 때문임 a*b의 결과가 이미
		 * int 타입의 값(-1454759936)이므로 long 형으로 자동 형변환
		 */
		
		long a = 1000000L;
		long b = 2000000L;
		long c = a * b;
		System.out.println(c);
	}
}

package com.exam;

/*
 * 원화를 입력받아 달러로 바꾸어 주는 프로그램을 구현하시오.
 * 달러 : 1$ = 1100원
 * 
 * 원화 입력: 3300원
 * 3300원은 $3.0 입니다.
 */

import java.util.*;

public class Ex05 {

	public static void main(String[] args) {
//		Scanner sc = new Scanner(System.in);
//		System.out.println("원화 입력 : ");	
//		int won = 0;
//		won = sc.nextInt();
//		
//		float result = 0.0f;
//		result = won / 1100;  
//		
//		System.out.printf("원화 %d는 달러 $%.1f 입니다.", won, result);

		final double rate = 1100.0;
		Scanner sc = new Scanner(System.in);
		System.out.print("원화 입력 : ");
		int won = sc.nextInt();

		// 달러 계산
		double dollar = won / rate;
		// 결과 출력
		System.out.println(won + "은 $" + dollar + "입니다.");
	}

}

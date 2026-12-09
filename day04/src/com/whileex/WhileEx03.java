package com.whileex;
/*
 * 사용자로부터 정수를 계속 입력받아 더한다.
 * 만약 0이 입력되면 지금까지 입력한 정수의 합계를 출력하고
 * 종료하는 프로그램을 구현하시오.
 * 
 */

import java.util.*;

public class WhileEx03 {
	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);

		// 변수 선언
		int n = 1, sum = 0;

		// while 문
		while (n != 0) {
			// 정수 입력 받기
			System.out.println("정수 입력 : ");
			n = sc.nextInt();
			sum += n;
		}
		System.out.println("지금까지 입력된 정수의 합계는 " + sum + "입니다.");
	}
}

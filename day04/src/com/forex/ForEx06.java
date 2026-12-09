package com.forex;

/*
 * 팩토리얼을 계산하는 프로그램을 구현하라.
 * 사용자로부터 n 이라는 수를 입력받아 입력은 
 * n 까지의 n!을 계산하는 프로그램을 구현하시오
 * 
 * n! = 1 x 2 x 3 x 4 x 5 x 6 = 120;
 * 6의 팩토리얼은 120 입니다.
 * 
 */

import java.util.*;

public class ForEx06 {

	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
		System.out.println("정수 입력 : ");

		int n = sc.nextInt();
		int fact = 1;

		for (int i = n; i > 0; i--) {
			fact *= i;

			if (i == 1) {
				System.out.printf(i + "=");
			} else {
				System.out.printf(i + "*");
			}
		}
		System.out.println(fact);
	}

}

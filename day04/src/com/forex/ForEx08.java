package com.forex;

/*
 * 사용자로부터 원하는 단을 입력받아 
 * 해당하는 구구단을 출력하는 프로그램을 구현하시오.
 * 단 2단에서 9단 사이의 수를 입력받아 출력하고
 * 범위를 벗어났을 경우 프로그램을 종료하게 하시오
 * 
 * 결과 : 
 * 원하는 단 : 7
 * 7 x 1 = 7
 * 7 x 2 = 7
 * 7 x 3 = 7
 * 7 x 4 = 7
 * 7 x 5 = 7
 * 7 x 6 = 7
 * 7 x 7 = 7
 * 7 x 8 = 7
 * 7 x 9 = 7
 * 
 * 원하는 단 : 11
 * 2~ 9까지의 정수만 입력가능합니다.
 */

import java.util.*;

public class ForEx08 {
	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
		System.out.println("원하는 단 : ");
		int n = sc.nextInt();

		if (n > 10) {
			System.out.println("2~ 9까지의 정수만 입력가능합니다.");
			return;
		} else {
			for (int i = 1; i < 10; i++) {
				System.out.println(n + " x " + i + " = " + n * i);
			}
		}
	}
}

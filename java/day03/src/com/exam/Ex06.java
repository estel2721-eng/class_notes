package com.exam;
/*
 * 두 자리의 정수를 입력받고, 십의 자리와 일의 자리가
 * 같은지를 판별하는 프로그램을 구현하시오.
 * 
 * 두 자리의 정수 입력 : 77
 * 10의 자리와 1의 자리가 같습니다.
 * 
 * 두 자리의 정수 입력 : 76
 * 10의 자리와 1의 자리가 같지 않습니다.
 * 
 * 두 자리의 정수 입력 : 100
 * 10 ~ 99 사이의 정수만 입력하세요.
 * 
 * 
 */

import java.util.*;

public class Ex06 {

	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
		System.out.println("두 자리의 정수 입력 : ");
		int n = sc.nextInt();

		if (n < 10 || n > 99) {
			System.out.println("10 ~ 99 사이의 정수만 입력하세요");
			return;
		}
		
		if (n / 10 == n % 10) {
			System.out.println("10의 자리와 1의 자리가 같습니다.");
		} else {
			System.out.println("10의 자리와 1의 자리가 같지 않습니다.");
		}
	}
}

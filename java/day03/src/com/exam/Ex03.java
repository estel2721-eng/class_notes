package com.exam;

/*
 * 사용자로부터 세개의 정수를 입력받아
 * 작은수부터 큰수를 순서대로 출력하는 프로그램
 * 1. swap 을 활용
 * 2. xor 연산자를 활용
 * 
 * 첫 번째 정수 : 16
 * 두 번째 정수 : 8 
 * 세 번째 정수 : 21
 * 
 */

import java.util.*;

public class Ex03 {
	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
		int n1 = 0, n2 = 0, n3 = 0, temp = 0;

		n1 = sc.nextInt();
		System.out.println("첫 번째 정수 : ");

		n2 = sc.nextInt();
		System.out.println("두 번째 정수 : ");

		n3 = sc.nextInt();
		System.out.println("세 번째 정수 : ");

		// swap 이용
		if (n1 > n2) {
			temp = n1;
			n1 = n2;
			n2 = temp;
		}
		if (n1 > n3) {
			temp = n1;
			n1 = n3;
			n3 = temp;
		}
		if (n2 > n3) {
			temp = n2;
			n2 = n3;
			n3 = temp;
		}
		System.out.printf("%d , %d , %d", n1, n2, n3);

		// xor 이용
		if (n1 < n2) {
			n1 = n1 ^ n2;
			n2 = n2 ^ n1;
			n1 = n1 ^ n2;
		}

		if (n2 < n3) {
			n1 = n1 ^ n3;
			n3 = n3 ^ n1;
			n1 = n1 ^ n3;
		}
		if (n2 > n3) {
			n2 = n2 ^ n3;
			n3 = n3 ^ n2;
			n2 = n2 ^ n3;
		}

		System.out.printf("%d , %d , %d", n1, n2, n3);

	}
}

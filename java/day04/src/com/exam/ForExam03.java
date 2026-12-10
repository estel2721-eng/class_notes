package com.exam;

import java.util.Scanner;

public class ForExam03 {
	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
		int n1, n2;

		for (;;) {
			System.out.println("첫번째 정수 : ");
			n1 = sc.nextInt();
			if (n1 == 0) {
				System.out.println("프로그램을 종료합니다.");
			// break;
			// return;
			System.exit(0);
			}
			System.out.println("두번째 정수 : ");
			n2 = sc.nextInt();
			System.out.println("두 정수의 합계 : " + (n1 + n2));

		}
	}
}

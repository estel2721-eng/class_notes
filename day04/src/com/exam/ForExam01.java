package com.exam;

import java.util.*;

public class ForExam01 {
	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);

		int sum = 0, n;
		System.out.println("정수 입력 : ");
		n = sc.nextInt();

		for (int i = 1; i <= n; i++) {
			sum += i;
		}

		System.out.println("1부터 " + n + "까지의 합계 : " + sum);
	}
}

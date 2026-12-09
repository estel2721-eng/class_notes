package com.nestedfor;

/*
 * 임의의 정수 
 */

import java.util.*;

public class Ex10 {

	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
		int n, sum = 0;
		System.out.println("정수 입력 : ");
		n = sc.nextInt();

		if (n < 10) {
			System.out.println("10이상의 정수를 입력해야 합니다.");
			return;
			// System.exit(0);
			// break;
		}
		for (int i = 0; i <= n; i++) {
			sum += i;
		}
		System.out.println("결과 :" + sum);
	}

}

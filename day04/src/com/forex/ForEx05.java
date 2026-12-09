package com.forex;

/*
 * 두 개의 정수를 입력받아서 그 사이에 존재하는 정수들의
 * 합계를 구하는 프로그램을 구현하시오.
 * 
 * 예시 5+3
 * 3+4+5
 * 
 * 결과
 * 첫번째 정수 : 7
 * 두번째 정수 : 2
 * 정수들의 합 27
 */
import java.util.*;

public class ForEx05 {
	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
		int n1, n2, sum = 0;

		System.out.println("첫번째 정수 : ");
		n1 = sc.nextInt();
		System.out.println("두번째 정수 : ");
		n2 = sc.nextInt();

		if (n1 > n2) {
			n1 = n1 ^ n2;
			n2 = n2 ^ n1;
			n1 = n1 ^ n2;
		}
		// 첫번째 정수가 두번째 정수보다 큰 경우 자리를 바꾼다
		for (int i = n1; i <= n2; i++) {
			sum = sum + i;
		}
		System.out.println(sum);

	}
}

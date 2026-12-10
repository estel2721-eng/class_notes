package com.forex;

// 1~10 까지의 합계를 구하는 프로그램을 구현

public class ForEx02 {
	public static void main(String[] args) {
		// 변수 선언
		// 합계를 누적 시켜 저장할 변수 선언
		int sum = 0;
		int i, j;
		for (i = 1; i < 10; i++) {
			// i 값이 반복될 때마다 값을 합과 더한다.
			// sum = sum + i;
			sum += i;
			// 반복 할 때마다 출력함
			System.out.printf("1부터 10까지의 합 : %3d\n", i, sum);
			System.out.println();

			// 두 개의 변수를 동시에 초기화, 증감시킴
			for (i = 0, j = 10; i <= 10; i++, j--) {
				System.out.printf("%d\t%d%n", i, j);
			}
		}
	}
}

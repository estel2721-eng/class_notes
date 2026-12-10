package com.forex;

/*
 * 사용자로부터 임의의 정수를 입력받아
 * 1부터 입력받은 정수까지의 전체의 합계
 * 짝수의 합계 홀수의 합계를 각각 출력하는 프로그램을 구현하시오.
 * 단 출력시 십단위로 하여 출력하라
 * 
 * 임의의 정수 :  59
 * 1 ~ 10 까지의 전체의 합 : 
 * 1 ~ 10 까지의 짝수의 합 : 
 * 1 ~ 10 까지의 홀수의 합 : 
 * 
 * 1 ~ 20 까지의 전체의 합 : 
 * 1 ~ 20 까지의 짝수의 합 : 
 * 1 ~ 20 까지의 홀수의 합 : 
 * 
 * 1 ~ 30 까지의 전체의 합 : 
 * 1 ~ 30 까지의 짝수의 합 : 
 * 1 ~ 30 까지의 홀수의 합 : 
 * 
 * 1 ~ 40 까지의 전체의 합 : 
 * 1 ~ 40 까지의 짝수의 합 : 
 * 1 ~ 40 까지의 홀수의 합 : 
 * 
 * 1 ~ 50 까지의 전체의 합 : 
 * 1 ~ 50 까지의 짝수의 합 : 
 * 1 ~ 50 까지의 홀수의 합 : 
 * 
 * 1 ~ 59 까지의 전체의 합 : 
 * 1 ~ 59 까지의 짝수의 합 : 
 * 1 ~ 59 까지의 홀수의 합 : 
 * 
 */
import java.util.*;

public class ForEx07 {

	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
		System.out.println("정수 입력 :");
		int n = sc.nextInt();
		int sum = 0;
		int even = 0;
		int odd = 0;

		for (int i = 1; i <= n; i++) {
			sum = sum + i;

			if (i % 2 == 0) {
				even = even + i;
			} else {
				odd = odd + i;
			}

			if (i % 10 == 0 || i == n) {
				System.out.printf("1 ~ %d 까지의 전체의 합 : %d\n", i, sum);
				System.out.printf("1 ~ %d 까지의 짝수의 합 : %d\n", i, even);
				System.out.printf("1 ~ %d 까지의 홀수의 합 : %d\n", i, odd);
				System.out.println();
			}
		}
	}
}

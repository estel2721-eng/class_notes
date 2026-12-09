package com.exam;

/*
 * 사용자로부터 숫자를 입력받고, 이 숫자의 각 자리의 합을 구하는 프로그램을 구현
 */
import java.util.*;

public class WhileExam03 {
	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
		int n = 0, sum = 0;
		System.out.print("숫자 입력(12345)");
		n = sc.nextInt();

		while (n != 0) {
			// n 을 10으로 나눈 나머지를 sum 에 더함
			sum += n % 10;
			System.out.printf("sum = %3d n %d", sum, n);
			n /= 10;
		}
		System.out.println("각 자리수의 합계 : " + sum);
	}
}

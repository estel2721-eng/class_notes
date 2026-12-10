package com.forex;

/*
 * 
 * 3의 승수를 입력하여 값을 출력하는 프로그램을 구현하시오.
 * 
 * 결과
 * 승수 입력 : 5
 * 3의 5승은 243입니다.
 * 
 */
import java.util.*;

public class ForEx10 {
	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
		System.out.println("정수 입력 : ");
		int n = sc.nextInt();
		int result = 1;

		for (int i = 1; i <= n; i++) {
			result *= 3;
		}
		System.out.println(result);
	}
}

package com.exam;
/*
 * 사용자로부터 임의의 정수를 입력받아 입력받은 정수가 
 * 2의 배수인지, 3의 배수인지, 2와 3의 배수인지, 2와 3의 배수가 아닌지를
 * 판별하는 프로그램을 구현하시오.
 * 
 * 결과
 * 정수입력 : 8
 * 8 ==> 2의 배수
 * 
 * 정수입력 : 9
 * 9 ==> 3의 배수
 * 정수입력 : 6
 * 6 ==> 2와 3의 배수
 * 정수입력 : 5
 * 5 ==> 2와 3의 배수가 아님
 * 
 */

import java.util.*;

public class Ex01 {

	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
		System.out.println("정수를 입력 : ");
		int n = sc.nextInt();

		if (n % 6 == 0) {
			System.out.println(n + "은 2와 3의 배수입니다.");
		} else if (n % 2 == 0) {
			System.out.println(n + "은 2의 배수입니다.");
		} else if (n % 3 == 0) {
			System.out.println(n + "은 3의 배수 입니다.");
		} else {
			System.out.println(n + "은 2와 3의 배수가 아닙니다.");
		}
	}

}

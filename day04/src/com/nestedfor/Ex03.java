package com.nestedfor;
/*
 * 사용자로부터 라인 수를 입력받아 별을 출력하는 프로그램을 구현하시오.
 * 결과
 * * 을 출력할 라인수 :
 * 
 * *
 * **
 * ***
 */

import java.util.*;

public class Ex03 {

	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
		System.out.println("*을 출력할 라인 수");
		int n, i, j;
		n = sc.nextInt();

		for (i = 0; i < n; i++) { // 행
			for (j = 0; j <= i; j++) { //열
				System.out.print("*"); //반복 수행문
			}
			System.out.println(); // 열을 다 처리한 후 줄바꿈
		}
	}

}

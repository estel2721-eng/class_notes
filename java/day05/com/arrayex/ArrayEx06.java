package com.arrayex;
/*
 * 사용자로부터 임의의 정수를 입력받아 입려받은 정수 개수만큼
 * 데이터를 입력받아 입력받은 수 수중 가장 큰 수를 출력하는 프로그램을 구현하시오.
 * 
 * 결과
 * 입력할 데이터 개수: 9
 * 데이터 입력: 4 7 9 1 3 2
 * 가장 큰 수: 9
 * 
 */

import java.util.*;

public class ArrayEx06 {
	public static void main(String[] args) {

		Scanner sc = new Scanner(System.in);
		System.out.println("입력할 데이터 개수 : ");
		int n = sc.nextInt();

		// 입력받은 개수만큼 공간 할당
		int arr[] = new int[n];

		System.out.println("데이터 입력 [공백 구분]: ");
		for (int i = 0; i < arr.length; i++) {
			arr[i] = sc.nextInt();
		}

		// 최대값을 저장할 변수를 선언
		int max = 0;
		for (int i = 0; i < arr.length; i++) {
			// 배열에 저장된 값이 max에 저장된 값보다 크면
			// 배열에 저장된 값을 max에 저장함
			if (arr[i] > max) {
				max = arr[i];
			}
		}
		System.out.println("가장 큰 수 : " + max);

	}
}

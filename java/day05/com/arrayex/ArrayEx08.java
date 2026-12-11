package com.arrayex;

/*
 * 학생수를 입력받고, 그 수만큼의 점수를 입력받아
 * 전체 학생 점수의 합계, 평균, 표준편차를 구하는 프로그램을 구현하시오.
 * 단, 배열을 활용
 * 
 * 결과
 * 학생수 3
 * 1번 학생 점수 : 90
 * 2번 학생 점수 : 82
 * 3번 학생 점수 : 64 
 * 
 * 합계 : 236
 * 평균 : 78.67
 * 표준편차 : 
 * 90 :
 * 82 :
 */

import java.util.*;

public class ArrayEx08 {

	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
		int n;
		int sum = 0;
		float avg = 0.0f;

		System.out.print("학생수 : ");
		n = sc.nextInt();

		int[] arr = new int[n];
		for (int i = 0; i < arr.length; i++) {
			System.out.println((i + 1) + "번 학생 점수 : ");
			arr[i] = sc.nextInt();
			sum += arr[i];
		}

		avg = sum / arr.length;

		System.out.println("----------------------");
		System.out.println("합계 : " + sum);
		System.out.println("평균 :" + avg);

		for (int i = 0; i < arr.length; i++) {
			System.out.println("표준편차 :" + (arr[i] - avg));
		}
	}

}

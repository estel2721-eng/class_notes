package com.exam;

/*
 * 정수를 몇개 저장할지 키보드로부터 개수를 입력받아(100보다 작은 수)
 * 정수배열을 생성하고, 이 배열에 1에서부터 100까지 범위의 정수를 랜덤하게 저장하라.
 * 배열에는 같은 수가 없도록 하고 저장된 값을 출력하는 프로그램을 구현하시오
 */

import java.util.*;

public class ArrayExam03 {

	// 배열이 저장된 값이 같은 지를 판별하는 메소드
	public static boolean eq(int a[], int from, int r) {
		for (int j = 0; j < from; j++) {
			if (a[j] == r) {
				return true;
				// 랜덤으로 생성한 값이 배열에 저장된 값과 같으면 true 를 반환
			}
		}
		return false;
	}

	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
		int n = 0;
		do {
			System.out.printf("정수를 몇 개 저장할까요? ");
			n = sc.nextInt();
		} while (n < 0 || n > 100);

		int[] arr = new int[n];

		for (int i = 0; i < arr.length; i++) {
			int r = (int) (Math.random() * 100 + 1);

			// 정수 r이 이미 배열 arr[0] ~ arr[i-1]까지 있는지를 검사
			if (eq(arr, i, r)) {
				i--; // 배열에 저장되어 있으면 i--
				continue;
			}
			arr[i] = r;
		}

		for (int i = 0; i < arr.length; i++) {
			System.out.print(arr[i] + "\t");
			if ((i + 1) % 10 == 0) {
				System.out.println();
			}
		}

		sc.close();
	}

}

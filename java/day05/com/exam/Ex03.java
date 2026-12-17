package com.exam;

/*
 * 2차원 배열을 이용하여 아래와 같이 출력되도록 프로그래밍을 구현하시오
 * 단, 레기드 배열을 활용
 * 
 * 1 2 3 4 5
 * 10 9 8 7 6
 * 11 12 13 14 15
 * 20 19 18 17 16
 */
public class Ex03 {

	public static void main(String[] args) {
		int arr[][] = new int[4][5];

		int n = 1;

		for (int i = 0; i < arr.length; i++) {

			if (i % 2 == 1) {
				// 홀수 인덱스 행: 오른쪽 → 왼쪽
				for (int j = arr[i].length - 1; j >= 0; j--) {
					arr[i][j] = n;
					n++;
				}

			} else {
				// 짝수 인덱스 행: 왼쪽 → 오른쪽
				for (int j = 0; j < arr[i].length; j++) {
					arr[i][j] = n;
					n++;
				}
			}

		}

		// 출력
		for (int i = 0; i < arr.length; i++) {
			for (int j = 0; j < arr[i].length; j++) {
				System.out.print(arr[i][j] + "  ");
			}
			System.out.println();
		}

	}

}

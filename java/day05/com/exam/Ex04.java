package com.exam;

/*
 * 2차원 배열을 이용하여 아래와 같이 출력되도록 프로그래밍을 구현하시오.
 * 
 * 20 16 12 8 4
 * 19 15 11 7 3
 * 18 14 10 6 2
 * 17 13 9 5 1
 * 
 */
public class Ex04 {

	public static void main(String[] args) {
		int arr[][] = new int[4][5];
		for (int i = 0; i < arr.length; i++) {
			for (int j = 0; j < arr[i].length; j++) {
//				int n = 20;
//				arr[i][j] = (n - i) - (arr.length * j);
				arr[i][j] = (arr.length * arr[i].length - i) - (arr.length * j);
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

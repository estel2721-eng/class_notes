package com.array2;

/*
 * 
 * int[][] arr = new int[2][];
 * arr[0] = new int[2][];
 * arr[0] = new int[2];
 * arr[1] = new int[3];
 * 
 */

public class ArrayEx02 {

	public static void main(String[] args) {
		int[][] arr;
		arr = new int[3][];

		// 배열에 데이터 저장
		// 각 행에 열의 크기 설정

		arr[0] = new int[2]; // 첫번째 배열의 크기 2
		arr[1] = new int[1]; // 두번째 배열의 크기 1
		arr[2] = new int[3]; // 세번째 배열의 크기 3

		arr[0][0] = 100;
		arr[0][1] = 200;

		arr[1][0] = 300;

		arr[2][0] = 400;
		arr[2][1] = 500;
		arr[2][2] = 600;

		// 배열에 저장된 값 출력
		for (int i = 0; i < arr.length; i++) {
			for (int j = 0; j < arr[i].length; j++) {
				System.out.println(arr[i][j] + " \t");
			}
			System.out.println();
		}
	}

}

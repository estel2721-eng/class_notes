package com.exam;

/*
 * 2차원 배열을 이용하여 아래와 같이 출력되도록 프로그래밍을 구현하시오
 * 단, 레기드 배열을 활용
 * 
 * 1 2 3 4
 * 5 6 7
 * 8 9
 * 10
 * 
 */
public class Ex02 {

	public static void main(String[] args) {
		// 2차원 배열 선언
		int arr[][] = new int[4][];

		int n = 1; // 배열에 저장할 값

		// 반복문을 이용하여 배열에 값 저장
		for (int i = 0; i < arr.length; i++) {
			arr[i] = new int[arr.length - i];
			for (int j = 0; j < arr[i].length; j++) {
				arr[i][j] = n;
				n++;
			}
		}

		
		// 배열에 저장한 값을 출력
		for (int i = 0; i < arr.length; i++) {
			for (int j = 0; j < arr[i].length; j++) {
				System.out.print(arr[i][j] + "  ");
			}
			System.out.println();
		}
	}

}

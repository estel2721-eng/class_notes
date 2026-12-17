package com.exam;

/*
 * 
 * 2차원 배열을 이용하여 아래와 같이 출력되도록 프로그래밍을 구현하시오.
 * 1  5  9  13  17  
 * 2  6  10  14  18  
 * 3  7  11  15  19  
 * 4  8  12  16  20  
 * 
 * 
 */
public class Ex05 {

	public static void main(String[] args) {
		int arr[][] = new int[4][5];
		for (int i = 0; i < arr.length; i++) {
			for (int j = 0; j < arr[i].length; j++) {
//				int n = 1;
//				arr[i][j] = (n + i) + (arr.length * j);

				arr[i][j] = (1 + i) + (arr.length * j);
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

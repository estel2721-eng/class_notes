package com.nestedfor;

/*
 * 
 */

public class Ex14 {

	public static void main(String[] args) {
		System.out.println();

		// 전체의 갯수 i * j * k
		// 전체 출력 개수 = 각 반복문의 반복 횟수의 곱
		int i, j, k;
		
		for (i = 1; i <= 3; i++) {
			for (j = 1; j <= 3; j++) {
				for (k = 1; k <= 3; k++) {
					System.out.print(i + " " + j + " " + k + "\t");
				}
				System.out.println();
			}
			System.out.println();
		}
	}

}

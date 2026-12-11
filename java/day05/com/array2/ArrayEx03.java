package com.array2;

public class ArrayEx03 {

	public static void main(String[] args) {
		// 2차원 배열의 선언과 초기화

		// 첫번째
		int[][] arr1 = new int[2][3];
		arr1[0][0] = 100;
		arr1[0][1] = 200;
		arr1[0][2] = 300;

		arr1[1][0] = 400;
		arr1[1][1] = 500;
		arr1[1][2] = 600;

		// 두번째
		int[][] arr2 = { 
				{ 100, 200, 300 }, 
				{ 200, 400, 600 } 
		};

		// 세번째

		int[][] arr3 = new int[2][3];
		int n = 1;
		for (int i = 0; i < arr3.length; i++) {
			for (int j = 0; j < arr3[i].length; j++) {
				arr3[i][j] = n * 100;
				n++;
			}
		}

		for (int i = 0; i < arr1.length; i++) {
			for (int j = 0; j < arr1[i].length; j++) {
				System.out.print(arr1[i][j] + "\t");
			}
			System.out.println();
		}

		System.out.println();

		for (int i = 0; i < arr2.length; i++) {
			for (int j = 0; j < arr2[i].length; j++) {
				System.out.print(arr2[i][j] + "\t");
			}
			System.out.println();
		}
		
		System.out.println();
		
		for (int i = 0; i < arr3.length; i++) {
			for (int j = 0; j < arr3[i].length; j++) {
				System.out.print(arr3[i][j] + "\t");
			}
			System.out.println();
		}

	}

}

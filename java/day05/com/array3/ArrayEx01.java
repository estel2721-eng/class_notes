package com.array3;

/*
 * 3차원 배열
 * 3차원 배열의 구성
 * 면 행 열로 구성됨
 * 
 * 3차원 배열선언
 * 자료형[][][] 배열명 = new 자료형 [면][행][열];
 * 
 * 면이 2개, 행이 3개, 열이 4개인 3차원 배열을 선언
 * int [][][] arr = new int[2][3][4];
 * 배열의 길이 : 24 ;
 * 
 * 3차원 배열의 길이
 * 면*행*열
 * 
 * Vector의 기본 초기 용량은 10이다.
 * 저장 공간이 부족하면 내부 배열의 용량을 2배로 확장한다
 * 10 → 20 → 40 → 80 → 160 ...
 */
public class ArrayEx01 {
	public static void main(String[] args) {
		int[][][] arr = new int[2][3][4];

		int v = 1;

		// 배열에 데이터를 저장
		for (int k = 0; k < arr.length; k++) { // 면
			for (int i = 0; i < arr[k].length; i++) {
				// 행 => [면의 인덱스].length
				for (int j = 0; j < arr[k][i].length; j++) {
					// 열 => [면의 인덱스][행의 인덱스].length
					arr[k][i][j] = v;
					v++;
				}
			}
		}

		System.out.println("면의 길이 : " + arr.length);
		System.out.println("행의 길이 : " + arr[0].length);
		System.out.println("열의 길이 : " + arr[0][0].length);
		System.out.println();

		// 배열에 저장된 데이터를 출력
		for (int k = 0; k < arr.length; k++) { // 면
			for (int i = 0; i < arr[k].length; i++) { // 행
				for (int j = 0; j < arr[k][i].length; j++) { // 열
					System.out.print(arr[k][i][j] + "\t");
				}
				System.out.println();
			}
			System.out.println();
		}

	}
}

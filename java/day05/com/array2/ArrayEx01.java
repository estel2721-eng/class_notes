package com.array2;

/*
 * 2차원 배열(다차원)
 * 
 * 배열 선언
 * 자료형[][] 배열명;
 * 배열명 = new 자료형[행][열];
 * 또는
 * 자료형[] 배열명[] 배열명;
 * 배열명 = new 자료형[행][열];
 * 
 * 초기화
 * 자료형[][] 배열명 = new 자료형[행][열]
 * 자료형[][] 배열명 = new 자료형[행][]; 
 * -> 래기드 배열, 비정형 배열
 *  	각 행마다 열의 길이가 서로 다른 2차원 배열
 * 배열명 = {{값1, 값2},{값3,값4},{값5,값6};
 * 
 * 
 */
public class ArrayEx01 {
	public static void main(String[] args) {
		// 배열선언
		int[][] test = new int[2][3];
		System.out.println("행의 크기 : " + test.length);

		// 2차원 배열의 열의 길이를 확인하려면 배열명[행 인덱스].length
		System.out.println("열의 크기 : " + test[0].length);

		// 첫번째 행
		test[0][0] = 100;
		test[0][1] = 200;
		test[0][2] = 300;
		
		// 두번째 행
		test[1][0] = 400;
		test[1][1] = 500;
		test[1][2] = 600;
		
		// 배열에 저장된 값 출력
		for (int i = 0; i < test.length; i++) {
			for (int j = 0; j < test[i].length; j++) {
				System.out.print(test[i][j] + "\t");
			}
			System.out.println();
		}
	}
}

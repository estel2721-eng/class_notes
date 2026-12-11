package com.arrayex;

/*
 * 임의의 숫자가 저장된 배열의 숫자 데이터 중
 * 짝수인 요소만 골라서 출력하고, 3의 배수인 요소도
 * 출력하는 프로그램을 구현하시오.
 * 
 * 임의의 숫자:  4 7 9 1 3 2 5 6 8
 * 
 * 출력
 * 전체 출력 : 4 7 9 1 3 2 5 6 8
 * 짝수 출력: 4 2 6 8 
 */
public class ArrayEx04 {

	public static void main(String[] args) {
		// 배열 선언 동시에 초기화
		int arr[] = { 4, 7, 9, 1, 3, 2, 5, 6, 8 };

		System.out.print("전체 출력 : ");
		for (int i = 0; i < arr.length; i++) {
			System.out.printf("%3d", arr[i]);
		}
		System.out.println();
		
		System.out.print("짝수 출력 : ");
		for (int i = 0; i < arr.length; i++) {
			if (arr[i] % 2 == 0) {
				System.out.printf("%3d", arr[i]);
			}
		}
		System.out.println();
		
		System.out.print("3의 배수 출력 : ");
		for (int i = 0; i < arr.length; i++) {
			if (arr[i] % 3 == 0) {
				System.out.printf("%3d", arr[i]);
			}
		}
		System.out.println();
	}

}

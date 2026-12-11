package com.arrayex;

public class ArrayEx02 {

	public static void main(String[] args) {
		// 배열 선언
		int[] arr;

		// 메모리 (공간) 할당
		arr = new int[10];

		/*
		 * 배열은 다음과 같이 선언과 동시에 메모리 할당 및 초기화가 가능하다.
		 * 
		 * int[] arr = new int[10]; int[] arr = {1,2,3,4,5,6,7,8,9,20}; int[] arr = new
		 * int{1,2,3,4,5,6,7,8,9,10};
		 * 
		 */

		// 배열 요소 사용(접근)
		arr[0] = 1;
		arr[1] = 2;
		arr[2] = 3;

		/*
		 * 값을 할당받지 못한 나머지 공간은 자동으로 초기화됨 int 형이므로 0
		 */

		// 배열에 저장된 데이터 값 출력
		System.out.println("arr[0] : " + arr[0]);
		System.out.println("arr[1] : " + arr[1]);

		System.out.println("arr[5] : " + arr[5]);
		System.out.println("arr[6] : " + arr[6]);

		// 배열에 인덱스의 범위가 벗어났을 경우 아래와 같은 에러 메세지가 출력됨
		// java.lang.ArrayIndexOutofBoundsException 에러가 남
//		System.out.println("arr[10] : " + arr[10]); 

		for (int i = 0; i < 10; i++) {
			System.out.print(arr[i]+"\t");
		}
	}

}

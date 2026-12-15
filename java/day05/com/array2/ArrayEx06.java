package com.array2;

/*
 * for 문을 이용하여 배열 복사
 */

public class ArrayEx06 {

	public static void main(String[] args) {
		int[] arr = new int[5];

		// arr 배열에 1 ~ 5까지의 정수를 저장
		for (int i = 0; i < arr.length; i++) {
			arr[i] = i + 1;
		}

		// 배열의 원본[변경전] 데이터
		System.out.println("배열에 저장된 데이터 : ");
		for (int i = 0; i < arr.length; i++) {
			System.out.print(arr[i] + "\t");
		}

		System.out.println();

		// 배열의 길이
		System.out.println("arr 배열의 길이 : " + arr.length);

		int temp[] = new int[arr.length * 2];
		System.out.print("temp 배열의 길이 : " + temp.length);

		System.out.println();

		// arr 배열에 저장된 데이터를 temp 배열에 복사
		for (int i = 0; i < arr.length; i++) {
			temp[i] = arr[i];
		}

		System.out.println("temp 배열에 저장된 데이터 : ");
		for (int i = 0; i < temp.length; i++) {
			System.out.print(temp[i] + " \t");
		}

		// temp 에 저장된 값을 arr 에 저장한다.
		arr = temp;

		System.out.println();

		System.out.println("arr 배열에 저장된 데이터 : ");
		for (int i = 0; i < arr.length; i++) {
			System.out.print(arr[i] + "\t");
		}

	}

}

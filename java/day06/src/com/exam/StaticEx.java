package com.exam;

/*
 * 2개의 static 메소드를 가진 ArrayUtil 클래스를 구현해보자. 코드의 실행 결과를 참고하여
 * concat() 와 print() 메소드를 작성하여 ArrayUtil 클래스를 완성하시오.
 */

class ArrayUtil {
	public static int[] concat(int[] a, int[] b) {
		// 배열 a와 배열 b를 연결한 새로운 배열을 리턴하는 코드를 작성
		int[] arr = new int[a.length + b.length];

		for (int i = 0; i < a.length; i++) {
			arr[i] = a[i];
		}
		System.out.println();

		for (int i = 0; i < b.length; i++) {
			arr[a.length + i] = b[i];
		}
//		System.arraycopy(b, 0, arr, 40, 50);
		return arr;
	}

	public static void print(int[] a) {
		System.out.print("[");

		for (int i = 0; i < a.length; i++) {
			System.out.print(a[i]);

			if (i < a.length - 1) {
				System.out.print(", ");
			}
		}

		System.out.println("]");
	}
}

public class StaticEx {
	public static void main(String[] args) {
		int[] arr1 = { 1, 5, 7, 9 };
		int[] arr2 = { 3, 6, -1, 100, 77 };
		int[] arr3 = ArrayUtil.concat(arr1, arr2);
		ArrayUtil.print(arr3);
	}
}

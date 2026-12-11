package com.arrayex;

/*
 * char 자료형 배열에 알파벳 대소문자를 저장하고
 * 저장된 배열의 전체 요소를 출력하는 프로그램을 구현하시오.
 * 단, 배열에 저장은 반복문을 통해서 저장한다.
 * 
 */
public class ArrayEx05 {

	public static void main(String[] args) {
		/* 알파벳 대문자 배열 구성 첫번째 방법 */

//		char[] arr1;
//		arr1 = new char[26];
//		arr1[0] = 'A';
//		arr1[1] = 'B';
//		arr1[2] = 'C';
//		arr1[3] = 'D';
//		arr1[25] = 'Z';

		/* 두번째 방법 */
//		char[] arr2 = { 'A', 'B', 'C', 'D', 'E', 'F', 'G', 'H', 'Z' };

		/* 세번째 방법 */
//		char[] arr3 = new char[26];
//		for (int i = 0, b = 65; i < arr3.length; i++, b++) {
//			arr3[i] = (char) b;
//		}

		char[] arpha = new char[26];
		for (int i = 0; i < arpha.length; i++) {
			arpha[i] = (char) ('A' + i);
		}
		for (int i = 0; i < arpha.length; i++) {
			System.out.printf("%3c", arpha[i]);
		}

	}

}

package com.nestedfor;

/*
 * 
 */
public class Ex16 {

	public static void main(String[] args) {

		int[] arr = { 10, 20, 30, 40, 50 };
		int sum = 0;

//		for (int i = 0; i < arr.length; i++) {
//			sum += arr[i];
//		}
//		System.out.println("합계 : " + sum);
//		
//		for(int i = 0; i<5; i++) {
//			sum += arr[i];
//		}

		
		for (int i : arr) {
			sum += i;
		}
		System.out.println("합계 : " + sum);
	}
}

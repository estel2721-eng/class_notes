package com.nestedfor;

/*
 * 
 */
public class Ex06 {
	public static void main(String[] args) {
//		for (int i = 0; i < 4; i++) {
//
//			for (int j = i; j < 4; j++) {
//				System.out.print(" ");
//			}
//
//			for (int j = 0; j <= i * 2; j++) {
//				System.out.print("*");
//			}
//			System.out.println();
//
//		}
//
//		for (int i = 0; i < 5; i++) {
//
//			for (int j = 0; j < i; j++) {
//				System.out.print(" ");
//			}
//
//			for (int j = i + 1 * i; j < 9; j++) {
//				System.out.print("*");
//			}
//			System.out.println();
//
//		}

		int k = 0;
		for (int i = 1; i <= 9; i++) {
			if (i >= 1 && i <= 5) {
				for (int j = i; j < 5; j++) {
					System.out.print(" ");
				}
				for (int j = 1; j <= i * 2 - 1; j++) {
					System.out.print("*");
				}
				System.out.println();
			} else {

				for (int j = 5; j < i; j++) {
					System.out.print(" ");
				}
				for (int j = i; j >= k; j--) {
					System.out.print("*");
				}

				k += 3;
				System.out.println();
			}
		}

	}
}

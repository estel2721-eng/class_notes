package com.nestedfor;

/*
 * 2x1=2 3x1=3 4x1=4 5x1=5
 * 6x9=54 7x9=63 8x9=72 9x9=81
 * 
 */
public class ForEx12 {
	public static void main(String[] args) {
		for (int k = 2; k < 10; k += 4) {

			for (int j = 1; j < 10; j++) {
				for (int i = k; i < k + 4; i++) {
					System.out.print(i + "*" + j + "=" + (i * j) + "\t");
				}
				System.out.println();
			}
			System.out.println();
		}
	}
}

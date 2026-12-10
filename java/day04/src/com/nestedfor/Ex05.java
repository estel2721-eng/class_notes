package com.nestedfor;

public class Ex05 {

	public static void main(String[] args) {
		for (int i = 0; i < 5; i++) {
			
			for (int j = 0; j < i; j++) {
				System.out.print(" ");
			}

			for (int j = i + 1 * i; j < 9; j++) {
				System.out.print("*");
			}
			
		}

	}

}

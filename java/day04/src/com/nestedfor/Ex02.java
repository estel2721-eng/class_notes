package com.nestedfor;

public class Ex02 {
	public static void main(String[] args) {

		for (char a = 'A'; a <= 'Z'; a++) {
			for (char b = a; b <= 'Z'; b++) {
				System.out.print(b);
			}
			System.out.println();
		}

		for (char a = 'A'; a <= 'Z'; a++) {
			for (char b = 'A'; b <= 'Z' - (a - 'A'); b++) {
				System.out.print(b);
			}
			
			System.out.println();
		}
	}

}

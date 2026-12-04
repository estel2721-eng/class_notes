package com.operex;

public class OperatorEx06 {
	public static void main(String[] args) {
		char c = 'a';
		for (int i = 0; i < 26; i++) {
			System.out.print(c++);
		}
		System.out.println();

		c = 'A';
		for (int i = 0; i < 26; i++) {
			System.out.print(c++);
		}
		System.out.println();

		c = '0';
		for (int i = 0; i < 10; i++) {
			System.out.print(c++);
		}
		System.out.println();

		char lowerCase = 'a';
		char upperCase = (char) (lowerCase - 32);
		System.out.println(upperCase);

		upperCase = 'A';
		lowerCase = (char) (upperCase + 32);
		System.out.println(lowerCase);
	}
}

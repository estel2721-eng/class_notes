package com.exam;

public class StringEx01 {
	public static void main(String[] args) {

		String[] names = { "Kim", "Park", "Yi" };

		for (int i = 0; i < names.length; i++) {
			System.out.println("names[" + i + "] : " + names[i]);
		}

		String str = names[2];
		System.out.println("name : " + str);
		names[2] = "Han";

		// 향상된 for문
		for (String s : names) {
			System.out.println(s);
		}
	}
}
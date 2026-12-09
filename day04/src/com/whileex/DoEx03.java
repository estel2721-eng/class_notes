package com.whileex;

public class DoEx03 {
	public static void main(String[] args) {
		int n = 1, sum = 0, plus = 1;
		do {
			plus = -plus;
			sum += plus * (n * n);
			n++;
		} while (n <= 100);
		
		System.out.println(sum);
	}
}

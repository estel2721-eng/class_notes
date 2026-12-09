package com.whileex;

/* 
 * 아래의 식을 계산하여 합을 구하는 프로그램을 구현하시오
 * -1^2+2^2-3^2+4^2 ..................-99^2+100^2
 * 결과 5050
 */
//public class WhileEx04 {
//	public static void main(String[] args) {
//		int n = 0, sum = 0, num = 0;
//		while (n < 100) {
//			++n;
//			if (n % 2 == 1) {
//				num = -(n * n);
//			} else {
//				num = n * n;
//			}
//			sum += num;
//		}
//		System.out.println(sum);
//	}
//}

public class WhileEx04 {
	public static void main(String[] args) {
		int n = 1, sum = 0, plus = 1;
		while (n <= 100) {
			plus = -plus;
			sum += plus * (n * n);
			n++;
		}
		System.out.println(sum);
	}
}

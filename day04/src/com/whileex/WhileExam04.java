package com.whileex;

/*
 * 1부터 몇까지 더하면 누적합계가 100을 넘지 않는
 * 제일 큰 수가 되는지를 알아보는 프로그램을 구현하시오.
 * 
 */
public class WhileExam04 {
	public static void main(String[] args) {
		int sum = 0;
		int i = 0;

		while (sum <= 100) {
			++i;
			sum += i;
			System.out.printf("%d ==> %d\n", i, sum);
		}
	}
}

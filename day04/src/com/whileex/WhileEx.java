package com.whileex;

/*
 * -50에서 1까지의 수를 출력하는 프로그램을 구현하시오
 * 단 한줄에 5개씩 출력하고, 수들 사이의 간격을 탭으로 표시하
 *
 * -50 -49 -48 -47 -46
 * -50 -49 -48 -47 -46
 * 
 */
public class WhileEx {
	public static void main(String[] args) {
		int n = -51, cnt = 0;
		while (n < 1) {
			n++;
			cnt++;
			System.out.print(n + "\t");
			if (cnt % 5 == 0) {
				System.out.println();
			}
		}
	}
}

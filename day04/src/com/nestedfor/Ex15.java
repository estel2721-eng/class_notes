package com.nestedfor;

/*
 * 중첩 반복문을 이용하여 i 와 j 를 1 부터 5까지 1씩 증가 시키면서
 * i 와 j 값을 쌍으로 출력하는 프로그램
 * 
 */
public class Ex15 {
	public static void main(String[] args) {
		int i, j;
		for (i = 1; i <= 5; i++) {
			for (j = 1; j <= 5; j++) {
				if (i == j) {
					System.out.printf("[%d, %d]", i, j);
				} else {
					System.out.printf("%7c",' ');
				}
			}
			System.out.println();
		}
	}
}

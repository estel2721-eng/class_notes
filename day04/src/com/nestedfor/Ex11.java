package com.nestedfor;

/*
 * 다중 for 문을 이용한 구구단 출력
 */
public class Ex11 {
	public static void main(String[] args) {

		for (int i = 2; i < 10; i++) {
			System.out.println("구구단 " + i + "단");
			for (int j = 1; j < 10; j++) {
				System.out.println(i + "*" + j + "=" + (i * j));
			}
			System.out.println();
		}

	}
}

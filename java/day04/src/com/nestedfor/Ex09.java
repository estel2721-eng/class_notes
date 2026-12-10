package com.nestedfor;

/*
 * continue
 * 반복문에서 사용되며 어느 특정 문장이나 여러문장을
 * 건너뛰고자 할 때 사용하는 제어문
 */
public class Ex09 {

	public static void main(String[] args) {
		int sum = 0;
		for (int i = 0; i <= 20; i++) {
			// 짝수 제외
			if (i % 2 == 0) {
				continue;
			}
			sum += i;
			// 출력
			System.out.println(i + " : " + sum);

		}

	}

}

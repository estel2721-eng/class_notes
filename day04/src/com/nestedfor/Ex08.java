package com.nestedfor;
/*
 * 문제)
 * 사용자로부터 임의의 정수를 입력받아 입력받은 정수까지의 합을
 * 출력하고, 계속 진행할 것인지를 판단하는 프로그램을 구현하시오.
 * 계속 진행할 경우 Y or y, 끝낼 경우 N or n
 * 단 정수의 범위는 1~1000 안에서만 처리하도록 한다.
 * 
 */

import java.io.*;

public class Ex08 {

	public static void main(String[] args) throws IOException {
		BufferedReader br = new BufferedReader(new InputStreamReader(System.in));

		// 변수 선언
		int n = 0, sum = 0;
		char ch;

		while (true) {

			do {
				System.out.println("임의의 정수 : ");
				n = Integer.parseInt(br.readLine());

			} while (n < 1 || n > 1000);

			// 1 부터 입력받은 수 n까지의 합계를 구함
			for (int i = 1; i <= n; i++) {
				sum += i;
			}
			System.out.println("1~" + n + "까지의 합계 : " + sum);
			sum = 0;

			System.out.printf("계속 진행 하시겠습니까? [Y/N] : ");
			ch = br.readLine().charAt(0);
			
			if (ch == 'n' || ch == 'N') {
				break;
			}
		}
	}

}

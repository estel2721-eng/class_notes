package com.operEx;

/*
 * 사용자로부터 임의의 정수를 입력받아
 * 입력받은 정수가 양수인지, 음수인지 0인지를 
 * 판정하는 프로그램을 구현하시오
 * 단, 입력은 Buffered 로 하고, 조건 삼항 연산자로 처리하시오.
 * 
*/

import java.io.*;

public class CondiEx02 {
	public static void main(String[] args) throws IOException {
		// BufferedReader 객체 생성
		BufferedReader br = new BufferedReader(new InputStreamReader(System.in));

		int n;
		String str;

		// 1. 입력
		System.out.print("정수 입력 : ");
		n = Integer.parseInt(br.readLine());

		// 2. 연산 처리 -> n < 0 : 음수, n == 0 : 0, n > 0 : 양수
		str = n < 0 ? "음수" : (n == 0 ) ? "영" : "양수";
		
		System.out.println(str);
		
		// 3. 결과 출력

	}
}

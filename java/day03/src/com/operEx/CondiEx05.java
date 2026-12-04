package com.operEx;
/*
 * 문제 ) 숫자 1개 입력 받아서 성별 판별
 *  - 1이면 남성 2이면 여성
 */

import java.io.*;

public class CondiEx05 {

	public static void main(String[] args) throws IOException{
		BufferedReader br = new BufferedReader(new InputStreamReader(System.in));

		System.out.print("숫자를 입력해주세요 : ");
		int num;
		String str;

		// br.readLine() -> 문자열 그대로 읽어옵니다.
		// Integer.parseInt -> 문자열 1을 숫자 1로 바꿔줍니다.
		// num = System.in.read() - 48 
 		num = Integer.parseInt(br.readLine());
		str = (num == 1) ? "남성" : (num == 2) ? "여성" : "1번 또는 2번을 입력해주세요";
		
		System.out.println(str);
	}

}

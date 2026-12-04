package com.exam;
/*
 * 사용자로부터 임의의 알파벳 한 문자를 입력받아
 * 입력받은 알파벳이 모음일 경우만 출력하시오.
 * 단 대소문자 모두 적용하도록 한다.
 * 또한 알파벳이 이외의 문자가 입력되면 입력 오류 처리하시오
 * 
 * 결과
 * 알파벳 한 문자 입력 : A
 * 모음 OK ~~~~~
 * 
 */

import java.util.*;

public class Ex04 {
	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
		System.out.println("알파벳 한 문자 입력 :");

		char c = ' ';
		c = sc.next().charAt(0);
		c = Character.toLowerCase(c);

		if (c < 'a' || c > 'z') {
			System.out.println("입력 오류");
		} else if (c == 'A' || c == 'E' || c == 'I' || c == 'O' || c == 'U') {
			System.out.println("모음입니다");
		} else {
			System.out.println(" ");
		}
	}
}

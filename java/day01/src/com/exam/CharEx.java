package com.exam;

public class CharEx {

	public static void main(String[] args) {
		/*
		 * char : 2 byte( 주로 unicode로 사용) 아스키 코드 char ch = '\u0041' -> unicode 방식 ch =
		 * 65, ch = 'A; 아스키 코드 : 1바이트 문자를 표현함, 표현 범위 : 0 ~ 255 문자 범위 유니코드 (세계문자) : 2byte
		 * 문자로 표현함, 표현 범위 : 0~ 65535 문자 범위 세계 여러 국가의 문자를 (한글이나 한자같은 비영어권 문자 2바이트)까지
		 * 표현하기에 부족해서 1바이트를 추가로 할당해서 표현한 방식임 http://www.unicode.org/charts/PDF/UFF00.pdf
		 * 에서 참조함 *
		 */

		char ch1 = 'A';
		char ch2 = '\u0041';
		System.out.println(ch1);
		System.out.println(ch2);
		System.out.println("ch1 + ch2 :" + ch1 + ch2);
		System.out.println("ch1 + ch2 :" + (ch1 + ch2));
		System.out.println("ch1 + ch2 :" + (char)(ch1 + ch2));
	}

}

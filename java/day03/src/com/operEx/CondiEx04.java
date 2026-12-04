package com.operEx;

/* 問題）
 * 문자 하나를 입력받아 그 문자가 산술 연산자인지
 * 아닌지를 판정하는 프로그램을 구현하시오
 *
 * 두 개의 정수와
 */
import java.io.*;

public class CondiEx04 {
	public static void main(String[] args) throws IOException {
		char op = ' ';
		boolean bool = false;

		// 하나의 문자를 입력받는 설계
		System.out.print("산술 연산자를 입력(+,-,*,/) : ");
		op = (char) System.in.read();

		// 연산 처리
		bool = (op == '+' || op == '-' || op == '*' || op == '/') ? true : false;

		// 결과 출력
		System.out.println("' " + op + " 는 산술 연산자가 " + (bool ? "맞습니다.'" : "아닙니다.' "));
	}
}

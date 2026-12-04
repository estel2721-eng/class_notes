package com.exam;

import java.io.BufferedReader;
import java.io.InputStreamReader;

/*
 * 사용자로부터 임의의 두 정수와 연산자를 입력받아
 * 해당 연산자의 처리 결과를 출력하는 프로그램을 구현하시오
 * 단, if 문을 조건으로 하고 입력은 bufferedReader 으로 
 * 처리하고 연산 결과는 정수형으로 처리하시오
 * 
 * 결과 첫번째 정수: 10
 * 연산자 입력 [+,-,<,*,/,<,%]
 * 두번째 정수: 3
 * 10 % 3 = 1 
 *
 */

import java.io.*;

public class Ex02 {

	public static void main(String[] args) throws IOException {
		BufferedReader br = new BufferedReader(new InputStreamReader(System.in));

		int n1, n2, result;
		char c;

		c = ' ';
		n1 = 0;
		n2 = 0;
		result = 0;

		System.out.println("첫번째 정수 입력 : ");
		n1 = Integer.parseInt(br.readLine());

		System.out.println("연산자 입력 : ");
		// c = br.readLine().charAt(0);
		c = (char)System.in.read();
		System.in.read(); // '\r' 버리기
		System.in.read(); // '\n' 버리기
		// System.in.skip(2) => 2개 한번에 버리기

		System.out.println("두번째 정수 입력 : ");
		n2 = Integer.parseInt(br.readLine());
		
		
		// switch case 문
		switch (c) {
		case '-':
			result = n1 - n2;
			break;
		case '+':
			result = n1 + n2;
			break;
		case '*':
			result = n1 * n2;
			break;
		case '/':
			result = n1 / n2;
			break;
		default:
			System.out.println("산술 연산자가 아닙니다.");
		}
		
		System.out.printf("%d " + "%c" + " %d = " + result, n1, c, n2);
	}
}

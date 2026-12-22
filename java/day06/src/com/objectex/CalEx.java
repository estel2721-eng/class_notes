package com.objectex;

import java.io.*;

public class CalEx {

	public static void main(String[] args) throws IOException {

		BufferedReader br = new BufferedReader(new InputStreamReader(System.in));

		int n1, n2, result = 0;
		char op;

		System.out.print("첫번째 정수 : ");
		n1 = Integer.parseInt(br.readLine());

		do {
			System.out.print("연산자 [+,-,*,/,%] : ");
			op = br.readLine().charAt(0);

		} while (op != '+' && op != '-' && op != '*' && op != '/' && op != '%');

		System.out.print("두번째 정수 : ");
		n2 = Integer.parseInt(br.readLine());

		switch (op) {
		case '+':
			result = Cal.add(n1, n2);
			break;
		case '-':
			result = Cal.sub(n1, n2);
			break;
		case '*':
			result = Cal.multi(n1, n2);
			break;
		case '/':
			result = Cal.division(n1, n2);
			break;
		case '%':
			result = Cal.per(n1, n2);
			break;
		}

		Cal.display(n1, op, n2, result);
	}
}
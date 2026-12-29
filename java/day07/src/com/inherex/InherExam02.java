package com.inherex;

/*
 * 실행 결과 
 * 임의 두 정수 입력(공백 구분) : 20 15
 * 연산자 입력[ + - / * ] : -
 * 20 - 15 = 5
 * 
 * A Class
 *  두 정수를 입력받아 저장할 변수 선언
 *  연산자를 입력받아 저장할 변수
 *  결과를 출력할 메소드
 * 
 * B Class
 * 	A Class 를 상속받아
 *  입력기능, 연산기능
 */

import java.io.*;

class AClass {
	protected int x, y;
	protected char op;

	public void write(double result) {
		System.out.printf("%d %c %d = %.2f%n", x, op, y, result);
	}
}

class BClass extends AClass {
	boolean input() throws IOException {
		BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
		System.out.println("임의 두 정수 입력(공백 구분) : ");
		String temp = br.readLine(); // "20 15"
		String[] str = temp.split("\\s"); // {"20", "15"}

		if (str.length != 2) {
			return false;
		}

		// str 배열에 저장된 값이 문자열이므로 정수형으로 변환
		x = Integer.parseInt(str[0]);
		y = Integer.parseInt(str[1]);

		System.out.println("연산자 입력 [+ - * / ] : ");
		op = (char) System.in.read();

		// 입력된 연산자 맞는지를 검중
		if (op == '+' || op == '-' || op == '*' || op == '/') {
			return true;
		}

		return false;
	}

	double calc() {
		double result = 0;

		switch (op) {
		case '+':
			result = x + y;
			break;
		case '-':
			result = x - y;
			break;
		case '*':
			result = x * y;
			break;
		case '/':
			result = (double) x / y;
			break;
		}

		return result;
	}
}

public class InherExam02 {
	public static void main(String[] args) throws IOException {
		BClass bc = new BClass();

		if (bc.input()) {
			double result = bc.calc();
			bc.write(result);
		} else {
			System.out.println("입력값이 잘못되었습니다.");
		}

	}
}

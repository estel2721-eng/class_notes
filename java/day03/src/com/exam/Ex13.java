package com.exam;

/* 문]


산술연산자를 입력받아 계산하는 프로그램을 구현하시오.
연산자는 +, -, *, / 의 네가지로 하고 피연산자는 모두 실수로 한다.
단, 0으로 나누기시 "0으로 나눌 수 없습니다."를 출력하고 종료하도록 한다.
*		출력하고 종료하도록 하고, switch ~ case 문을 활용하시오.
결과 
첫번째 정수 : 2
*		연산자[+,-,*,/] : + 
두번째 정수 : 4
2+4의 계산 결과는 6
*/
import java.util.*;

public class Ex13 {

	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
		int a, b, result;
		String op;

		System.out.print("첫번째 정수 : ");
		a = sc.nextInt();
		System.out.print("연산자[+,-,*,/] : ");
		op = sc.next();
		System.out.print("두번째 정수 : ");
		b = sc.nextInt();

		switch (op) {
		case "+":
			result = a + b;
			break;
		case "-":
			result = a - b;
			break;
		case "*":
			result = a * b;
			break;
		case "/":
			if (b == 0) {
				System.out.println("0으로 나눌 수 없습니다.");
				return;
			}
			result = a / b;
			break;
		default:
			System.out.println("사칙 연산자가 아닙니다.");
			return;
		}
		System.out.println(a + " " + op + " " + b + " 의 계산 결과는 " + result);
	}

}
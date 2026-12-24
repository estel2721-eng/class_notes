package com.exam;

import java.util.*;

/*
 * 각 클래스명 : 더하기 Add 빼기 Sub 곱하기 Mul 나누기 Div
 * 
 * 더하기,빼기,곱하기,나누기를 수행하는 각 클래스를 구성하시오
 * 클래스 모두 다음과 같은 필드와 메소드를 가진다.
 * 
 * 필드 int 타입의 a,b
 * 메소드
 * void setValue(int a, int b) : 정수 값을 객체 내에 저장
 * int calculate() : 연산하고 결과를 리턴
 * 
 * main() 메소드에서는 두 정수와 연산자를 입력받고
 * 각 클래스에서 연산을 실행할 수 있는 객체를 생성하고
 * setValue()와 calculate()메소드를 호출하여 결과를 출력하도록 구현하시오.
 * 
 * 결과
 * 두 정수와 연산자 입력 : 8 7 + 
 * 15
 * 
 * 클래스명 Calc
 * main() 메소드에서는 두 정수와 연산자를 입력받고 
 * 각 클래스에서 연산을실행할 수 있는 객체를 생성하고 
 * setValue()와 calculate() 메소드를 호출하여 결과를 출력하도록 구현하시오
 */
class Add {
	int x, y;

	public void setValue(int x, int y) {
		this.x = x;
		this.y = y;
	}

	public int calculate() {
		return x + y;
	}
}

class Sub {
	int x, y;

	public void setValue(int x, int y) {
		this.x = x;
		this.y = y;
	}

	public int calculate() {
		return x - y;
	}
}

class Mul {
	int x, y;

	public void setValue(int x, int y) {
		this.x = x;
		this.y = y;
	}

	public int calculate() {
		return x * y;
	}
}

class Div {
	int x, y;

	public void setValue(int x, int y) {
		this.x = x;
		this.y = y;
	}

	public int calculate() {
		return x / y;
	}
}

public class Calc {

	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
		System.out.print("두 정수와 연산자 입력 : ");

		int x = sc.nextInt();
		int y = sc.nextInt();
		String c = sc.next();

		switch (c) {
		case "+":
			Add add = new Add();
			add.setValue(x, y);
			System.out.println(add.calculate());
			break;
		case "-":
			Sub sub = new Sub();
			sub.setValue(x, y);
			System.out.println(sub.calculate());
			break;
		case "*":
			Mul mul = new Mul();
			mul.setValue(x, y);
			System.out.println(mul.calculate());
			break;
		case "/":
			Div div = new Div();
			div.setValue(x, y);
			System.out.println(div.calculate());
			break;

		default:
			System.out.println("다시 입력해주세요");
		}
	}
}

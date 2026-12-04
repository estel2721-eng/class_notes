package com.condition;

/* 
 * 조건문
 * if, switch case
 * 
 * 1. if
 * - 만일 ~ 이라면 : if 조건이 참이면(true)면 
 * 	바로 밑에 있는 문장을 수행한다 
 * 	문장이 하나이상이면 블레이스({})로 묶어서 처리
 *  조건문은 주로 if 문이 많이 사용되며, 
 *  처리할 경우의 수가 많을 때는 if 보다 switch 문이 효율적이다.
 *  
 *  형식
 *  if(조건식) { // 조건식을 작성할 때 비교연산자를 사용한다.
 *  조건이 참일 때 처리할 문장을 적는다.
 *  }
 */
public class IfEx01 {

	public static void main(String[] args) {
		int x = 0;
		System.out.printf("x = %d 일때, 참인 것은 %n", x);

		if (x == 0) // true
			System.out.println("x == 0");
		if (x != 0) // false
			System.out.println("x != 0");
		if (!(x == 0)) // false
			System.out.println("!(x == 0)");
		if (!(x != 0)) // false
			System.out.println("!(x != 0)");

		System.out.println();
		
		x = 1;
		
		System.out.printf("x = %d 일때, 참인 것은 %n", x);
		if (x == 0) // true
			System.out.println("x == 0");
		if (x != 0) // false
			System.out.println("x != 0");
		if (!(x == 0)) // false
			System.out.println("!(x == 0)");
		if (!(x != 0)) // false
			System.out.println("!(x != 0)");
		
	}

}

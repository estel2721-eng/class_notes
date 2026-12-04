package com.operex;

/*
 * 논리연산자
 * &&(AND), ||(OR)
 * 
*/
public class OperatorEx10 {
	public static void main(String[] args) {
		boolean a = false;
		boolean b = false;
		if ((a = 4 > 3) || (b = 5 > 7)) {
			System.out.println(a);
			System.out.println(b);
			// Error 발생
			// 이유는 지역변수 이기 때문에 초기화가 필요함
			
			
		}
	}
}

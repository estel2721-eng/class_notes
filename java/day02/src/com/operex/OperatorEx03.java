package com.operex;

public class OperatorEx03 {
	public static void main(String[] args) {
		
		// java 에서 byte 끼리 산술연산을 하면 자동으로 int 형변환이 됨
		byte a = 10;
		byte b = 20;
		byte c = (byte)(a * b);
		// 컴파일 에러가 발생한다.
		// a 와 b 모두 int 형보다 작은 byte 형이기 때문에 
		// 연산자 '+' 는 두개의 피연산자들의 자료형을 int 형으로
		// 변환한 후 덧셈연산을 수행한다.
		// 그래서 명시적으로 형변환이 필요함
		System.out.println(c);
		
		
	}
}

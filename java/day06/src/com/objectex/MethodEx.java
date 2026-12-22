package com.objectex;

/*
 * 메소드
 * - 메소드란 객체가 알 수 있는 동작을 정의하는 것
 * - 특정 작업을 수행하는 일련의 문장들을 하나로 묶은 것
 * - 인스턴스 메소드와 클래스 (static) 메소드로 나뉜다.
 * 
 * 메소드 구성
 * [접근 제한자][반환형][메소드명](자료형 인자1, 자료형인자1){
 * 	수행문1;
 * 	수행문2;
 * }
 * 
 * [접근 제한자]
 * 		자바에서 객체나 멤버들에 대한 접근을 제한하는 방법이다.
 * 		public, protected, default, private 의 종류로 나뉜다.
 * [반환형]
 * 		메소드에서 해야할 일들을 마치고 마지막으로 메소드를 호출한 곳으로 돌려준다는 의미임
 * 		반환하는 값의 자료형을 의미함
 * [메소드명]
 * 		사용자가 정의하여 붙이는 이름
 * 		단, api 에 예약되어 있는 예약어로는 정의할 수 없음
 * 
 * 인자
 * - Argument 라고도 하며 이것은 메소드를 호출할 때 필요에 따라
 * 	 특정 값을 제공해주기 위해 미리 선언하는 것을 의미하며
 * 	 메소드 호출시에 반드시 인자의 자료형과 개수가 일치해야한다.
 * 
 * 수행문 
 * - 연산이나 수식을 처리하여 결과를 만들어냄
 */

public class MethodEx {
	public int add(int x, int y) {
		return x + y;
		// int result = i + j;
		// return result;
	};

	public int sub(int x, int y) {
		return x - y;
		// int result = x - y;
		// return result;
	};

	public int multi(int x, int y) {	
		return x * y;
		// int result = x * y;
		// return result;
	};

	public int division(int x, int y) {
		return x / y;
	}
}



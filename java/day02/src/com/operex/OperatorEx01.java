package com.operex;

public class OperatorEx01 {

	public static void main(String[] args) {
		int i = 5, j = 0;
//		i++; // i = i + 1;-> 후위 연산자: 값이 먼저 대입된 후 연산을 한다.
		j = i++;

		System.out.println(i);
		System.out.println(j);

		i = 5; // 값을 다시 5로 초기화
		j = 0;
//		++i; // -> 전위 연산자: 값이 대입 되기 전에 연산을 먼저 처리한 후 대입
		j = ++i;
		System.out.println(i);
		System.out.println(j);

		System.out.println();

		i = 5;
		j = 5;

		System.out.println(i++);
		System.out.println(j++);
		System.out.println();

		i = -10;
		i = +i;
		System.out.println(i);

		i = -10;
		i = -i;
		System.out.println(i);
		/*
		 * 부호 연산자 '-'는 피연산자의 부호를 반대로 변경한 결과를 반환한다.
		 * 피연산자가 음수이면 양수, 양수이면 음수가 연산의 결과가 된다.
		 * 부호 연산자는 boolean형과 char형을 제외한 기본형에만 사용한다.
		 */
	}
}

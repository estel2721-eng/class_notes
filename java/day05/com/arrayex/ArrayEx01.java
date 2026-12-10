package com.arrayex;
/* 배열
- 배열이란 크기와 성격이 같은 일련의 원소들이 모여
  공동의 집합 구조를 갖는 자료의 집합체를 의미한다.
  또한 동질적인 성격을 가진 자료들에 대하여 개별적으로 
  자료형(Data Type)을 부여하지 않고 하나의 이름을
  가지고 처리할 목적으로 사용한다.


- 자바에서의 배열은 다음과 같은 순서에 의해 사용된다.
  1. 배열선언 -> 2. 배열에 메모리할당 -> 3. 배열 요소의 이용
  
- 자바에서 하나의 배열은 하나의 객체(참조 자료형)로 인식한다.
- 동일한 자료형이 여러 개 반복될 때 이를 하나의 변수명으로 관리하며,
  각각의 구분은 순차적인 첨자(인덱스)를 사용한다.


- 배열 -> 참조(reference) 자료형이며, 크기는 4바이트임

형식과 구조
 1차원 배열선언
     선언 : int[] 배열명; 또는 int 배열명[];
	 초기화 : 배열명 = new 자료형[개수];
	 		   배열명 = {값1, 값2, 값3, 값4};
			   배열명 new int[] {값1, 값2, 값3, 값4};


	 ※ new 연산자에 의해 할당되면 자동으로 초기화가 됨
*/

public class ArrayEx01 {

	public static void main(String[] args) {
// 배열 선언
		char[] ch;
// 배열 초기화
		ch = new char[4];
// 배열의 선언과 동시에 초기화
		int[] c = new int[4];

// 배열에 값을 저장(할당)
		/*
		 * ch[0] ='J'; ch[1] ='A'; ch[2] ='V'; ch[3] ='A';
		 */
		ch = new char[] { 'J', 'A', 'V', 'A' };
//char[] ch = {'J','A','V','A'};
		c[0] = 1;
		c[1] = 2;
		c[2] = 3;
		c[3] = 4;

		System.out.println("배열의 공간의 크기 : " + (Character.BYTES * ch.length));
// 배열에 저장된 값 출력
		for (int i = 0; i < 4; i++) {
			System.out.println("ch[" + i + "] : " + ch[i]);
		}
		System.out.println();
		for (int i = 0; i < 4; i++) {
			System.out.println("c[" + i + "] : " + c[i]);
		}
	}
}

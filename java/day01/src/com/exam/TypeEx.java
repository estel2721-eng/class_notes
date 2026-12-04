package com.exam;

public class TypeEx {

	public static void main(String[] args) {
		/* 
		 * 상수와 변수
		 * 	상수 : 항상 일정한 값을 유지하는 데이터
		 *  변수 : 특정 상황에 따라 변하는 데이터를 의미함
		 *  	 -> 상수를 저장하거나 보관하는 공간
		 *  변수명 : 변수의 이름을 정의하는 것
		 *  자료형 : 변수의 크기를 미리 규정하여 만들어 둔 것
		 *  		상수나 변수의 유동적인 데이터를 저장할 수
		 *  		있는 크기를 규정하는 상태
		 *  
		 * 기본 자료형과 참조 자료형
		 * 	기본 자료형
		 * 	 - 자바 컴파일러에 의해서 해석되는 자료형
		 * 	   (boolean,char, byte, short, int, long, float, double)
		 * 	참조 자료형
		 *	 - 자바 API 에서 제공되거나 프로그래머에 의해서 만들어진
		 *	   클래스를 자료형으로 선언하는 경우(배열, 클래스)
		 *
		 */
		
		// boolean : 유일한 논리 자료형, 크기는 1byte 이지만 사용은 1bit 만 사용함
		boolean b = true;
		System.out.println("변수 b의 값은 : " + b);
		System.out.print("boolean 의 크기는 : " + Byte.MIN_VALUE+ "~");
		System.out.println(Byte.MAX_VALUE);
	}

}

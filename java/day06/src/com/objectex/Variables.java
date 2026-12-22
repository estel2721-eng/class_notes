package com.objectex;

/*
 * 변수				위치				변수 생성 시기
 * 클래스 변수			클래스 영역		메모리에 올라 갈 때
 * 인스턴스 변수		클래스 영역		인스턴스(객체)가 생성될 때
 * 
 * ------------------------------------------------------
 * 지역변수			메소드 내부		변수 선언되어서 처리될 때
 * 
 */
public class Variables {
	// 클래스 영역
	int i; // 인스턴스 변수
	static int si; // 클래스 변수(static 변수, 공유변수)

	// 메소드(함수)
	void method() {
		// 메소드 영역
		int i = 0; // 지역변수
		System.out.println(i);
	}
}

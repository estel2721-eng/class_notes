package com.objectex;

/*
 * 1. 변수 : 하나의 데이터를 저장할 수 있는 공간
 * 2. 배열 : 같은 종류의 여러 데이터를 하나의 집합으로 
 * 3. 구조체 : 서로 관련된 여러 데이터를 종류에 상관없이 하나의 집합으로 저장
 * 4. 클래스 : 데이터와 함수의 겨랍(구조체 + 함수)
 */
public class Tv {
	// TV의 속성(멤버, 변수, 필드)
	String color;
	boolean power;
	int channel;
	static int a;

	// TV의 기능 (메소드)
	void power() {
		power = !power;
	} // 전원 on/off

	void channelUp() {
		channel++;
	}; // 채널변경

	void channelDown() {
		channel--;
	};
}

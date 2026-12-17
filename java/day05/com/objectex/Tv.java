package com.objectex;

public class Tv {
	//	TV의 속성(멤버, 변수, 필드)
	String color;
	boolean power;
	int channel;
	static int a;

	// TV의 기능 (메소드)
	void power() {power = !power;} // 전원 on/off
	void channelUp() {channel++;}; // 채널변경
	void channelDown() {channel--;}; 
}

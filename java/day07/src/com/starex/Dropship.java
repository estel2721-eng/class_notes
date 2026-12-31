package com.starex;

public class Dropship extends Unit {

	@Override
	void move(int x, int y) {
		System.out.println("천천히 진행하라 => x : " + x + " , y : " + y);
	}

	@Override
	void stop() {
		System.out.println("스탑");
	}

	@Override
	void message() {
		System.out.println("명령을 기다리겠습니다.");
	}

}

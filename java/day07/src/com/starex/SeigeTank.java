package com.starex;

public class SeigeTank extends Unit {

	@Override
	void move(int x, int y) {
		System.out.println("빨리 빨리 움직여");
	}

	@Override
	void stop() {
		System.out.println("목적지가 어디인가요?");
	}

	@Override
	void message() {
		System.out.println("출발, 포위해서 공격하라.");
	}

	void changeMode() {
		System.out.println();
	}
}

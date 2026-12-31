package com.abstractex;

public abstract class Player {

	boolean pause = false; // 일시정지 여부
	int currentPos = 0; // 현재 재생 위치

	// 추상 메서드
	abstract void play(int pos);

	abstract void stop();

	// 일반 메서드
	public void play() {
		play(currentPos); // 현재 위치에서 재생
	}

	public void pause() {

		if (pause) { // 일시정지 상태라면
			pause = false;
			play(currentPos); // 현재 위치에서 다시 재생
		} else { // 재생 중이라면
			pause = true;
			stop(); // 재생 중단
		}

	}
}
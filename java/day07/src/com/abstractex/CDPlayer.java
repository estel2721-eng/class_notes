package com.abstractex;

public class CDPlayer extends Player {

	int currentTrack = 1; // 현재 트랙 번호

	public void nextTrack() {
		currentTrack++;
		System.out.println(currentTrack + "번 트랙으로 이동");
	}

	public void preTrack() {
		if (currentTrack > 1) {
			currentTrack--;
			System.out.println(currentTrack + "번 트랙으로 이동");
		}
	}

	@Override
	void play(int pos) {
		currentPos = pos;
		pause = false;
		System.out.println(currentPos + "초부터 재생합니다.");
	}

	@Override
	void stop() {
		System.out.println("재생을 중단합니다.");
	}
}
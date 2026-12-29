package com.inher;

public class CaptionTv extends Tv {
	boolean caption; // 캡션 상태를 의미하는 필드

	void displayCaption(String text) {
		if (caption) {
			System.out.println(text);
		}
	}
}

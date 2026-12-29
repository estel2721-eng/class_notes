package com.inher;

public class TvMain {

	public static void main(String[] args) {
		CaptionTv cv = new CaptionTv();
		cv.channel = 10; // 채널이란 필드는 부모의 멤버 필드
		cv.channelUp(); // 11 메소드는 부모의 멤버 메소드
		// 부모 클래스로부터 상속받은 멤버들임
		System.out.println(cv.channel);
		cv.displayCaption("Hello World");
		cv.caption = true;
		cv.displayCaption("Hello World");
	}

}

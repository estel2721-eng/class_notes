package com.objectex;

public class TvEx01 {

	public static void main(String[] args) {

		// 객체 생성
		Tv tv = new Tv();
		// 클래스 객체명 = new 생성자();
		
		tv.channel = 6;
		System.out.println("현재 Tv 채널은 " + tv.channel + "번 입니다.");
		
		tv.channelUp();
		System.out.println("현재 Tv 채널은 " + tv.channel + "번 입니다.");
		
		tv.channelDown();
		System.out.println("현재 Tv 채널은 " + tv.channel + "번 입니다.");
		
	}

}

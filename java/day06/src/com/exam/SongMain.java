package com.exam;
/*
 * 노래 한 곡을 나타내는 song 클래스를 작성하시오.
 * 
 * 필드는 다음과 같다.
 * - 노래의 제목을 나타내는 title
 * - 노래가 발표된 년도를 나타내는 year
 * - 국적을 나타내는 country
 * 
 * 생성자와 메서드는 다음과 같다.
 * - 생성자 2개 : 기본 생성자와 매개변수로 모든 필드를 초기화하는 생성자
 * - 노래 정보를 출력하는 show() 메소드
 * - main() 메서드에서는 1978년, 스웨덴 국적의 ABBA 가 부른 "Dancing Queen"을
 * 	 Song 객체로 생성하고 show() 메소드를 호출하여 노래의 정보를 출력하도록 구현하시오.
 * 
 * 결과
 * 1978년 스웨덴 국적의 ABBA 가 부른 "Dancing Queen"
 * 
 */
public class SongMain {

	public static void main(String[] args) {
		Song mySong = new Song("Dancing Queen", 2026, "스웨덴");
		mySong.show();
	}

}

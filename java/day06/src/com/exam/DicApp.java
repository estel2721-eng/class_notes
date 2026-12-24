package com.exam;

/*
 * Dictionary 클래스가 있다
 * Dictionary 클래시의 kor() Eng() 메소드와 
 * DicApp 라고 하는 실행클래스를 작성하고 
 * 아래와 같은 결과가  출력 되도록 구현하시오
 */
import java.util.*;

class Dictionary {
	private static String[] kor = { "사랑", "아기", "돈", "미래", "희망" };
	private static String[] eng = { "love", "baby", "money", "future", "hope" };

	public static String kor2Eng(String word) {
		// 검색하는 코드
		for (int i = 0; i < kor.length; i++) {
			if (kor[i].equals(word)) {
				return eng[i];
			}
		}
		return null;
	}

}

public class DicApp {
	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
		System.out.println("한영 단어 검색 프로그램 입니다.");
		while (true) {
			System.out.print("한글 : ");
			String kor = sc.next();
			if (kor.equals("그만")) {
				System.out.println("프로그램을 종료합니다.");
				return;
			}
			String eng = Dictionary.kor2Eng(kor);
			if (eng == null) {
				System.out.println(kor + "은(는) 저의 사전에 없습니다.");
			} else {
				System.out.println(kor + "은(는) " + eng + "입니다.");
			}
		}
	}
}

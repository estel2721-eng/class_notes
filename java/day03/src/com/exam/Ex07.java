package com.exam;

/*
 * 돈의 금액을 입력받아 오만원권, 만원권, 천원권, 
 * 500원짜리 동전, 100원짜리 동전, 50원짜리 동전
 * 
 */

import java.util.*;

public class Ex07 {

	final static int oman = 50000;
	final static int man = 10000;
	final static int cheon = 1000;
	final static int obaek = 500;
	final static int baek = 100;
	final static int osip = 50;
	final static int sip = 10;
	final static int ilwon = 1;

	public static void main(String[] args) {
		// 돈의 종류를 변수로 선언해서 상수화 시킨다.
		// final 키워드가 붙은 변수는 초기화 후 변경할 수 없다

		int result, money;

		Scanner sc = new Scanner(System.in);

		System.out.print("돈 입력 : ");
		money = sc.nextInt();

		// 오만원권
		result = money / oman;
		money = money % oman;

		if (result > 0) {
			System.out.println("오만원권 : " + result + " 매 ");
		}
		// 만원권
		result = money / man;
		money = money % man;

		if (result > 0) {
			System.out.println("만원권 : " + result + " 매 ");
		}
		// 천원권
		result = money / cheon;
		money = money % cheon;

		if (result > 0) {
			System.out.println("천원권 : " + result + " 매 ");
		}
		// 오백원
		result = money / obaek;
		money = money % obaek;

		if (result > 0) {
			System.out.println("오백원 : " + result + " 매 ");
		}
		// 백원
		result = money / baek;
		money = money % baek;

		if (result > 0) {
			System.out.println("백원 : " + result + " 매 ");
		}
		// 오십원
		result = money / osip;
		money = money % osip;

		if (result > 0) {
			System.out.println("오십원 : " + result + " 매 ");
		}
		// 십원
		result = money / sip;
		money = money % sip;

		if (result > 0) {
			System.out.println("십원 : " + result + " 매 ");
		}
		// 일원
		result = money / ilwon;
		money = money % ilwon;

		if (result > 0) {
			System.out.println("일원 : " + result + " 매 ");
		}

	}

}

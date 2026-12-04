package com.ioex;

/*
 * Scanner
 *  ->	키보드로 부터 입력된 키를 단순한 바이트 정보로
 * 		응용프로그램에게 제공한다. 응용프로그램을 제공받은
 *		바이트 정보를 문자나, 숫자로 변환해야하는 번거로움이 있음.
 *		그래서 키보드에서 입력된 키를 문자, 숫자, 문자열 등을 
 *		사용자가 원하는 타입으로 변환해주는 기능을 가지고 있는
 *		클래스가 Scanner 클래스임
 *
 *		스캐너를 사용하려면 객체를 먼저 생성해야함
 *		Scanner sc = new Scanner(System.in);
 *
 *		Scanner 클래스의 주요 메소드
 *		nextInt(), nextFloat(), nextDouble(), nextLong() - 기본자료형
 *		next(), nextLine() -> 문자
 *
 *		next()		: 문자열을 리턴함
 *		nextLine()	: '\n'을 포함하는 한 라인을 읽고 -> '\n'을 버린 나머지
 *
*/
import java.util.*;

public class ScanEx01 {
	public static void main(String[] args) {
		// 스캐너 객체 생성
		Scanner sc = new Scanner(System.in);

		// 한 문자 입력
		System.out.print("학점 입력 : ");
		// 문자열에서 특정 위치에 있는 문자 하나를 꺼내는 메소드
		char ch = sc.next().charAt(0);
		
		System.out.print("이름 입력 : ");
		// 공백을 포함하지 않음
		String name = sc.next();
		// 공백을 포함하여 줄 끝까지 읽음
		sc.nextLine();
		
		System.out.print("주소 입력 : ");
		String address = sc.nextLine();
		
		System.out.println("주민번호 입력 : ");
		String jumin = sc.nextLine();
		char gender = jumin.charAt(7);
		
		System.out.println("성별 : " +gender);
		System.out.println("학점 : " + ch);
		System.out.println("이름 : " + name);
		System.out.println("주소 : " + address);
		System.out.println("주민번호 : " + jumin);
		
	}
}

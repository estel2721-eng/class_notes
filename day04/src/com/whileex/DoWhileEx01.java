package com.whileex;

/*
 * do ~ while 문
 * - while 문과는 달리 do{}를 무조건 한번 수행 후 값을 비교함
 * - while (조건식) 뒤에 ; 세미콜론을 생략하면 오류가 발생함
 * - 사용자의 입력 제한을 위해서 주로 사용함
 * 
 * 형식
 *  초기값 설정
 *  do {
 *  수행할 문장;
 *  증감값;
 *  } while 조건식
 */
import java.io.*;

public class DoWhileEx01 {
	public static void main(String[] args) throws IOException {
		int menu = 0;
		do {
			System.out.println("1. 회원가입");
			System.out.println("2. 회원조회");
			System.out.println("3. 회원수정");
			System.out.println("4. 회원탈퇴");
			System.out.println("0. 프로그램 종료");

			System.out.println("메뉴 선택 : ");

			menu = System.in.read() - 48;
			System.in.read();
			System.in.read();

		} while (menu != 1 && menu != 2 && menu != 3 && menu != 4 && menu != 0);
		{
			System.out.println("선택하신 메뉴는 " + menu + "번입니다.");
		}
	}
}

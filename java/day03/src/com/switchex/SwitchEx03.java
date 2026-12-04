package com.switchex;
/*
 * 주민번호를 입력받아서 성별을 판별하는 프로그램을 구현하시오.
 * 남성: 1,3 
 * 여성: 2,4
 */
import java.util.*;
public class SwitchEx03 {
	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
		System.out.println("주민번호를 입력해주세요 : ");
		
		char gender = sc.next().charAt(7);
		
		switch(gender) {
		case '1': case '3':
			System.out.println("남성입니다");
			break;
		case '2': case '4':
			System.out.println("여성입니다.");
			break;
		default:
			System.out.println("유효하지 않은 주민번호입니다.");
		}
	}
}

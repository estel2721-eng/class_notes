package com.switchex;

import java.util.*;

public class SwitchEx06 {

	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
		System.out.print("주민번호 입력 : ");
		char gender = sc.next().charAt(7);

		switch (gender) {
		case '1': case '3':
			switch (gender) {
			case '1':
				System.out.println("2000년 이전 출생 남성");
				break;
			case '3':
				System.out.println("2000년 이후 출생 남성");
				break;
			}
			break;
			
		case '2': case '4':
			switch(gender) {
			case '2':
				System.out.println("2000년 이전 출생 여성");
				break;
			case '4':
				System.out.println("2000년 이후 출생 여성");
				break;
			}
			break;
			
		default:
			System.out.println("숫자를 다시 입력해 주세요");
			break;
		}

	}

}

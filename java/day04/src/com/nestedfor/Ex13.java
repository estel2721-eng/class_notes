package com.nestedfor;

/*
 * 문)
 * 
 * 소문자 알파벳을 하나 입력받고 아래와 같이 출력되는 프로그램을 구현하시오.
 * 소문자 입력 : e
 * abcde
 * abcd
 * abc
 * ab
 * a
 * 
 */
import java.util.*;

public class Ex13 {

	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
		System.out.print("소문자 입력 : ");
		char c = sc.next().charAt(0);
		
		if (c < 'a' || c > 'z') {
			System.out.println("소문자 알파벳이 아닙니다.");
			return;
		}
		for (char i = c; i >= 'a'; i--) {
			for (char j = 'a'; j <= i; j++) {
				System.out.print(j);
			}
			System.out.println();
		}

	}

}

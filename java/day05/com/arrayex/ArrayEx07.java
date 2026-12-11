package com.arrayex;

/*
 * 처음 입력받은 인원수 만큼 학생이름과 전화번호를 입력받아
 * 저장하고 출력하는 프로그램을 구현하시오.
 * 
 * 결과
 * 인원수 : 3 
 * 이름과 전화번호(1)[공백구분] : 가길동 010-1111-1111
 * 이름과 전화번호(2)[공백구분] : 가길동 010-2222-2222
 * 이름과 전화번호(3)[공백구분] : 가길동 010-3333-3333
 * 
 * 출력
 * --------------------
 * 전체 인원 수 : 3
 * --------------------
 * 이름   전화번호
 * 가길동  010-1111-1111
 * 나길동  010-2222-2222
 * 다길동  010-3333-3333
 * --------------------
 * 
 */

import java.util.*;

public class ArrayEx07 {
	public static void main(String[] args) {
//		Scanner sc = new Scanner(System.in);
//		System.out.print("전체 인원 수 : ");
//		int n = sc.nextInt();
//		System.out.println("--------------------");
//
//		String[] arr1 = { "가길동", "나길동", "다길동", "라길동", "마길동" };
//		String[] arr2 = { "010-1111-1111", "010-2222-2222", "010-3333-3333", "010-4444-4444", "010-5555-5555" };
//
//		for (int i = 0; i < n; i++) {
//			System.out.print(arr1[i] + "\t" + arr2[i] + "\n");
//		}

		int n;

		Scanner sc = new Scanner(System.in);
		System.out.println("--------------------");
		System.out.print("전체인원 수 : ");
		n = sc.nextInt();
		System.out.println("--------------------");
		String[] name = new String[n];
		String[] phone = new String[n];

		// 반복문을 활용하여 이름과 전화번호를 입력받아 저장함
		for (int i = 0; i < name.length; i++) {
			System.out.print("이름과 전화번호(" + (i + 1) + ")[공백구분] : ");
			name[i] = sc.next();
			phone[i] = sc.next();
		}

		// 인원수와 이름과 전화번호를 출력
		for (int i = 0; i < name.length; i++) {
			System.out.println("이름" + "\t" + "전화번호");
			System.out.print(name[i] + "\t" + phone[i] + "\n");
		}
	}
}

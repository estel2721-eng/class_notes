package com.condition;

import java.util.*;

public class IfEx02 {
	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);

		int n;
		System.out.print("숫자 하나 입력 : ");
		n = sc.nextInt();

//		if (n == 0) {
//			System.out.println("입력하신 숫자는 0 입니다.");
//		}
//		if (n != 0) {
//			System.out.println("입력하신 숫자는 0 이 아닙니다.");
//		}
//		if (n != 0) {
//			System.out.println("입력하신 숫자는 0 이 아닙니다.");
//			System.out.printf("입력하신 숫자는 %d 입니다.", n);
//		}
		if (n == 0) { // true
			System.out.println("입력하신 숫자는 0 입니다.");
		} else { // false
			System.out.println("입력하신 숫자는 0 이 아닙니다.");
			System.out.printf("입력하신 숫자는 %d 입니다.", n);
		}
	}
}

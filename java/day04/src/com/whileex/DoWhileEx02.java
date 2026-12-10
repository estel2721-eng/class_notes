package com.whileex;

import java.util.*;

public class DoWhileEx02 {
	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
		int jumsu = 0;

		/*
		 * while (true) { jumsu = sc.nextInt(); if (jumsu < 0 || jumsu > 100) {
		 * System.out.println("점수의 범위를 벗어났습니다."); } else { break; } }
		 */
		do {
			jumsu = sc.nextInt();
			if (jumsu < 0 || jumsu > 100) {
				System.out.println("점수의 범위를 벗어났습니다.");
			} else {
				break;
			}
		} while (jumsu < 0 || jumsu > 100);
	}
}

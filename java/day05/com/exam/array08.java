package com.exam;

/*
 * 로또 번호 프로그램 구현
 * 정수로 1~ 45 까지의 수를 입력받아 랜덤으로 6개의 정수를 생성하라
 */

import java.util.*;

public class array08 {

	public static void main(String[] args) {
		int arr[] = new int[45];
		int num[] = new int[6];

		for (int i = 0; i < num.length; i++) {
			num[i] = (int) (Math.random() * 45 + 1);
//			System.out.print(num[i] + "\t");
			for (int j = 0; j < i; j++) {
				if (num[i] == num[j]) {
					i--;
					break;
				}
			}
		}

		for (int i = 0; i < num.length; i++) {
			System.out.print(num[i] + "\t");
		}

	}

	
}

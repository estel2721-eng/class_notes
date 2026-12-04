package com.condition;

import java.util.*;

public class IfEx05 {
	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
		int score;
		char grade, op;
		// A+ : 98 점 이상
		// A0 : 94 ~ 97점
		// A~ : 94점 미만
		System.out.print("점수 입력 : ");
		score = sc.nextInt();

		if (score >= 90) {
			grade = 'A';
			if (score >= 98) {
				op = '+';
			} else if (score <= 94) {
				op = '-';
			}
		} else if (score >= 80) {
			grade = 'B';
			if (score >= 88) {
				op = '+';
			} else if (score <= 84) {
				op = '-';
			}
		} else if (score >= 70) {
			grade = 'C';
			if (score >= 78) {
				op = '+';
			} else if (score <= 74) {
				op = '-';
			}
		} else if (score >= 60) {
			grade = 'D';
			if (score >= 68) {
				op = '+';
			} else if (score <= 64) {
				op = '-';
			}
		} else {
			grade = 'F';
		}
		
		System.out.printf("당신의 점수는 %d 입니다./n", score);
		System.out.printf("당신의 학점은 %c 입니다.", grade);
	}
}

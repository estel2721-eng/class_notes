package com.condition;

/*
 * 중첩 if 
 * if 문 안에 if 문을 포함하고 있는 조건문임
 * 
 * 형식 
 * if(조건식) { // 조건이 참일 떄
 * 	if(조건식){
 * 		
 * 	}else{ // 조건이 거짓일 때
 * 	
 * 	}
 * 
 * 점수와 학년을 입력받아 60점 이상이면 합격, 
 * 미만이면 불합격을 출력하되 단 학년이 4학년일 경우 70점
 * 이상이어야 합격으로 처리할 수 있다.
 * 
 * 
 */

import java.util.*;

public class IfEx04 {
	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
		int score, year;

		System.out.print("점수 입력 : ");
		score = sc.nextInt();

		System.out.print("학년 입력 : ");
		year = sc.nextInt();

		if (score >= 60) {
			if (year != 4) {
				System.out.println("합격입니다.");
			} else if (score >= 70) {
				System.out.println("합격입니다.");
			} else {
				System.out.println("불합격입니다.");
			}
		} else {
			System.out.println("불합격입니다.");
		}
	}
}

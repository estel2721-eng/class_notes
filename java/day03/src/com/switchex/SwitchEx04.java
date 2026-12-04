package com.switchex;
/*
 * 학점
 */
import java.util.*;
public class SwitchEx04 {

	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
		System.out.println("점수 입력 : ");
		int score;
		score = sc.nextInt();
		char grade;
		
		switch(score/10) {
		case 10:
			grade = 'A';
			break;
		case 9:
			grade = 'A';
			break;
		case 8:
			grade = 'B';
			break;
		case 7:
			grade = 'C';
			break;
		case 6:
			grade = 'D';
			break;
		default:
			grade = 'F';
		}
		System.out.printf("성적은 " + grade + "입니다.");
	}

}

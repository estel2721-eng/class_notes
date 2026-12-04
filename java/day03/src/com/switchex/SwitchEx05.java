package com.switchex;

import java.util.*;

public class SwitchEx05 {
	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);

		int kor, eng, math, sum = 0; // 국,영,수 총점
		float avg = 0.0f; // 평균
		char grade = ' '; // 학점

		System.out.print("국어 :");
		kor = sc.nextInt();
		System.out.print("영어 :");
		eng = sc.nextInt();
		System.out.print("수학 :");
		math = sc.nextInt();
		
		System.out.println("- - - - - - -");

		sum = kor + eng + math;
		avg = sum / 3.0f;

		System.out.println("총점 : " + sum);
		System.out.printf("평균 : %.2f \n",avg);

		switch ((int) (avg / 10)) {
		case 10: case 9:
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
			break;
		}
		
		System.out.printf("학점 : %c", grade);
	}

}

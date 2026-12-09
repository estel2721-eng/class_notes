package com.whileex;
/*
 * 국 영 수 점수를 입력받아 총점과 평균, 그리고 학점을 출력하는 프로그램을 작성하시오
 * 
 * 단, 국영수 점수 범위를 벗어나면 다시 입력받도록 프로그램하시오
 * do ~ while 문 활용	
 */

import java.util.*;

public class DoWhileEx03 {
	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
		int kor, eng, mat, sum = 0; // 국,영,수,합
		float avg = 0.0f; // 평균
		char hak = ' '; // 학점

		// 각 과목 점수를 입력받기
		do {
			System.out.println("국어 점수 : ");
			kor = sc.nextInt();

		} while (kor < 0 || kor > 100);

		do {
			System.out.println("영어 점수 : ");
			eng = sc.nextInt();
		} while (eng < 0 || eng > 100);

		do {
			System.out.println("수학 점수 : ");
			mat = sc.nextInt();
		} while (mat < 0 || mat > 100);

		sum = kor + eng + mat;
		avg = sum / 3.0f;

		switch ((int)avg / 10) {
		case 10:
			hak = 'A';
			break;
		case 9:
			hak = 'A';
			break;
		case 8:
			hak = 'B';
			break;
		case 7:
			hak = 'C';
			break;
		case 6:
			hak = 'D';
			break;
		default:
			hak = 'F';
			break;
		}
		System.out.println("총점 : " + sum);
		System.out.printf("평균 : %.2f%n", avg);
		System.out.printf("학점 : " + hak + "학점");
	}
}

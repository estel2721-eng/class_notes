package com.condition;

// 임의의 점수를 입력받아 그에 해당하는 학점을 출력하는 프로그램
import java.util.*;

public class IfEx03 {

	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);

		// 변수 선언
//		int score = 0;
		int kor, eng, mat, sum, score = 0;
		float avg = 0.f;
		char grade = ' '; // 학점을 저장하기 위한 변수, 공백으로 초기화

		System.out.print("국어 점수 입력 : ");
		kor = sc.nextInt();
		System.out.print("영어 점수 입력 : ");
		eng = sc.nextInt();
		System.out.print("수학 점수 입력 : ");
		mat = sc.nextInt();

		sum = kor + eng + mat;
		avg = sum / 3.0f;
		score = (int) avg;

		// score = sc.nextInt();

		if (score >= 90) {
			grade = 'A';
		} else if (score >= 80) {
			grade = 'B';
		} else if (score >= 70) {
			grade = 'C';
		} else if (score >= 60) {
			grade = 'D';
		} else { // 위의 조건이 아닌 경우
			grade = 'F';
		}
		
		System.out.println("총점은 " + sum + " 입니다.");
		System.out.printf("평균은 %.2f 입니다. %n", avg);
		System.out.println("학점은 " + grade + " 입니다.");
	}

}

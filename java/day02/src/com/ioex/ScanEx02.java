package com.ioex;

import java.util.*;

public class ScanEx02 {

	public static void main(String[] args) {

		Scanner sc = new Scanner(System.in);

		int kor, eng, mat, sum = 0;
		float avg = 0.0f;

		System.out.print("국어점수 : ");
		kor = sc.nextInt();
		System.out.print("영어점수 : ");
		eng = sc.nextInt();
		System.out.print("수학점수 : ");
		mat = sc.nextInt();

		sum = kor + eng + mat;
		avg = sum / 3.0f;

		System.out.println("총점 : " + sum + "점 입니다.");
		System.out.printf("평균 %.2f 점 입니다. ", avg);
	}
}

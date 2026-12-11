package com.array2;
/*
 * 국어, 영어, 수학, 세 과목을 배열에 저장하고
 * 각 과목별로 점수를 입력받아 배열에 저장한 후 출력하는 
 * 프로그램을 구현하시오.
 * 
 */

import java.io.*;

public class ArrayEx04_1 {

	public static void main(String[] args) throws IOException {
		BufferedReader br = new BufferedReader(new InputStreamReader(System.in));

		String[] subname = { "국어", "영어", "수학" };
		// 각 과목별 점수를 입력받아 총점을 저장할 배열 선언
		int[] sub = new int[subname.length + 1];
		// 0 : 국어 점수, 1: 영어 점수, 2 : 수학점수, 3 : 총점

		// do-while문 - 각 과목에서 올바른 점수를 입력받을 때까지 반복하기 위해 사용
		float avg = 0.0f;
		for (int i = 0; i < sub.length - 1; i++) {
			do {
				System.out.printf(subname[i] + " 점수 : ");
				sub[i] = Integer.parseInt(br.readLine());
			} while (sub[i] < 0 || sub[i] > 100);

			sub[sub.length - 1] += sub[i];
		}

		avg = (float) sub[sub.length - 1] / subname.length;

//		do {
//			System.out.printf("국어 : ");
//			sub[i] = Integer.parseInt(br.readLine());
//		} while (sub[i] < 0 || sub[i] > 100);
//
//		do {
//			System.out.printf("영어 : ");
//			sub[1] = Integer.parseInt(br.readLine());
//		} while (sub[1] < 0 || sub[1] > 100);
//
//		do {
//			System.out.printf("수학 : ");
//			sub[2] = Integer.parseInt(br.readLine());
//		} while (sub[2] < 0 || sub[2] > 100);

//		sub[3] = sub[0] + sub[1] + sub[2];
//		avg = (float) sub[3] / subname.length;

		System.out.println();
		System.out.println("총점 : " + sub[sub.length - 1]);
		System.out.printf("평균 : %.2f%n", avg);

	}

}

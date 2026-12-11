package com.array2;
/*
 * 국어, 영어, 수학, 세 과목을 배열에 저장하고
 * 각 과목별로 점수를 입력받아 배열에 저장한 후 출력하는 
 * 프로그램을 구현하시오.
 * 
 */

import java.io.*;

public class ArrayEx05 {

	public static void main(String[] args) throws IOException {
		BufferedReader br = new BufferedReader(new InputStreamReader(System.in));

		String[] subname = { "국어", "영어", "수학" };
		// 각 과목별 점수를 입력받아 총점을 저장할 배열 선언
		int[][] sub = new int[3][subname.length + 1];
		// 0 : 첫번째 사람, 2 : 두번째 사람, 3 : 세번째 사람
		// 0 : 국어 점수, 1 : 영어 점수, 2 : 수학점수, 3 : 총점

		// do-while문 - 각 과목에서 올바른 점수를 입력받을 때까지 반복하기 위해 사용
		float[] avg = new float[sub.length];

		for (int k = 0; k < sub.length; k++) {
			for (int i = 0; i < sub[k].length - 1; i++) {
				do {
					System.out.printf(subname[i] + " 점수 : ");
					sub[k][i] = Integer.parseInt(br.readLine());
				} while (sub[k][i] < 0 || sub[k][i] > 100);

				sub[k][sub[k].length - 1] += sub[k][i];
			}
			avg[k] = (float) sub[k][sub[k].length - 1] / subname.length;
		}

		for (int k = 0; k < sub.length; k++) {
			System.out.println();
			System.out.println((k + 1) + "번째 학생");
			System.out.println("총점 : " + sub[k][sub[k].length - 1]);
			System.out.printf("평균 : %.2f%n", avg[k]);
		}
	}

}

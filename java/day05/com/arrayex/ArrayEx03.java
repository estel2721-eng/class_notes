package com.arrayex;

public class ArrayEx03 {

	public static void main(String[] args) {
		int[] score = new int[5];
		int k = 1;

		score[0] = 50;
		score[1] = 60;
		score[k + 1] = 70; // score[2] = 70
		score[3] = 80;
		score[4] = 90;

//		int imsi = score[k + 2];
		
		
		// 배열에 저장된 모든 데이터 출력
		for(int i=0; i<score.length;i++) {
			System.out.printf("score[%d] : [%d]\n", i, score[i]);
		}
		
		for(int s : score) {
			System.out.println(s);
		}
		
	}

}
